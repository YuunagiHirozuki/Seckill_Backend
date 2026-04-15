import http from "k6/http";
import {check} from "k6";
import {Counter} from "k6/metrics";
import {randomIntBetween} from "https://jslib.k6.io/k6-utils/1.4.0/index.js";

// 自定义指标：真实记录后端返回“成功”的次数
const successOrders = new Counter("success_orders");
const failedOrders = new Counter("failed_orders");

const userPool = Array.from({length: 100000}, (_, i) => i + 1);

export const options = {
    scenarios: {
        seckill_qps: {
            executor: "constant-arrival-rate",
            rate: 1500, // 每秒请求数
            timeUnit: "1s",
            duration: "180s",
            preAllocatedVUs: 200,
            maxVUs: 2000,
        },
    },
    thresholds: {
        http_req_failed: ["rate<0.01"],
        http_req_duration: ["p(95)<500"],
    },
};

export default function () {
    const url = "http://localhost:8080/api/seckill/buy";

    const userId = userPool[randomIntBetween(0, userPool.length - 1)];

    const payload = JSON.stringify({
        userId,
        itemId: 1,
        quantity: 1,
    });

    const res = http.post(url, payload, {
        headers: {"Content-Type": "application/json"},
    });

    if (!res || res.status === undefined) {
        failedOrders.add(1);
        return;
    }

    let body;
    try {
        body = JSON.parse(res.body);
    } catch {
        body = {};
    }

    const status = body.status || "";

    const isSuccess = status === "QUEUED";
    const isFailed = status === "OUT_OF_STOCK" || status === "LIMIT_EXCEEDED";

    check(res, {
        HTTP200: (r) => r && r.status === 200,
        SUCCESS: () => isSuccess,
    });

    if (isSuccess) successOrders.add(1);
    if (isFailed) failedOrders.add(1);
}
