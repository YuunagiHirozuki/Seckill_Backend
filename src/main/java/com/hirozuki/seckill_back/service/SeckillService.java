package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.dto.OrderRequest;
import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.UUID;

@Service
public class SeckillService {

    private final StringRedisTemplate redisTemplate;
    private final ItemMapper itemMapper;
    private final RedisScript<Long> seckillScript;
    private final OrderService orderService;
    private final RabbitTemplate rabbitTemplate;

    public SeckillService(StringRedisTemplate redisTemplate,
                          ItemMapper itemMapper, RedisScript<Long> seckillScript, OrderService orderService, RabbitTemplate rabbitTemplate) {
        this.redisTemplate = redisTemplate;
        this.itemMapper = itemMapper;
        this.seckillScript = seckillScript;
        this.orderService = orderService;
        this.rabbitTemplate = rabbitTemplate;
    }

    public String seckill(Long userId, Long itemId, int quantity) {

        ensureRedisLoaded(itemId);

        String stockKey = "seckill:stock:" + itemId;
        String userKey = "seckill:user:" + itemId;
        String limitKey = "seckill:quantity_limit:" + itemId;

        String limitStr = redisTemplate.opsForValue().get(limitKey);

        if (limitStr == null) {
            throw new RuntimeException("限购数据未初始化: " + limitKey);
        }

        Integer limit = Integer.valueOf(limitStr);

        Long result = redisTemplate.execute(
                seckillScript,
                Arrays.asList(stockKey, userKey),
                userId.toString(),
                limit.toString(),
                String.valueOf(quantity)
        );

        if (result == null) {
            throw new RuntimeException("Lua脚本执行失败");
        }

        return switch (result.intValue()) {
            case 1 -> {

                OrderRequest request = new OrderRequest();//组装订单请求
                request.setOrderNo(UUID.randomUUID().toString());
                request.setUserId(userId);
                request.setItemId(itemId);
                request.setQuantity(quantity);

                rabbitTemplate.convertAndSend(
                        "seckill.exchange",
                        "seckill.key",
                        request
                );

                yield "queued";//进入队列
            }
            case 0 -> "out of stock";
            case 2 -> "limit exceeded";
            default -> "failed";
        };

    }

    // 懒加载
    private void ensureRedisLoaded(Long itemId) {

        String stockKey = "seckill:stock:" + itemId;
        String limitKey = "seckill:quantity_limit:" + itemId;

        if (!redisTemplate.hasKey(stockKey) || !redisTemplate.hasKey(limitKey)) {

            synchronized (this) {

                if (Boolean.FALSE.equals(redisTemplate.hasKey(stockKey))) {//todo:没有重新检查 limitKey。

                    Items item = itemMapper.selectById(itemId);

                    if (item == null) {
                        throw new RuntimeException("商品不存在");
                    }

                    redisTemplate.opsForValue().set(
                            stockKey,
                            String.valueOf(item.getStock())
                    );

                    redisTemplate.opsForValue().set(
                            "seckill:quantity_limit:" + itemId,
                            String.valueOf(item.getQuantityLimit())
                    );
                }
            }
        }
    }
}