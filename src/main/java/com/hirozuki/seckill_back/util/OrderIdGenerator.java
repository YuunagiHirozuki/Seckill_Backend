package com.hirozuki.seckill_back.util;

//时间戳+随机数
public class OrderIdGenerator {

    private OrderIdGenerator() {
        // 防止被实例化
    }

    public static String generate() {
        long timestamp = System.currentTimeMillis();
        int random = (int) (Math.random() * 10000);
        return timestamp + String.format("%04d", random);
    }
}