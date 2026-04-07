package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.entity.Orders;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import com.hirozuki.seckill_back.mapper.OrderMapper;
import com.hirozuki.seckill_back.util.OrderIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class OrderService {

    private final ItemMapper itemMapper;
    private final OrderMapper orderMapper;

    //构造器注入
    public OrderService(ItemMapper itemMapper, OrderMapper orderMapper) {
        this.itemMapper = itemMapper;
        this.orderMapper = orderMapper;
    }

    @Transactional
    public Map<String, Object> buy(Long itemId, int quantity) {

        Long userId = 1L; // 固定用户值

//        Items items = itemMapper.findById(itemId).orElseThrow(() -> new RuntimeException("商品不存在"));

//        Long price = items.getPrice();

        Items item = itemMapper.selectById(itemId);
        if (item == null) {
            throw new RuntimeException("商品不存在");
        }

        // 创建订单
        Orders orders = new Orders();
        orders.setId(OrderIdGenerator.generate());
        orders.setItemId(itemId);
        orders.setUserId(userId);
        orders.setQuantity(quantity);
        orders.setTotalPrice(quantity * item.getPrice());
        orders.setCreateTime(LocalDateTime.now());
        orders.setStatus("PENDING");

        orderMapper.insert(orders);

        // 原子扣库存
        int row = itemMapper.decreaseStock(itemId, quantity);

        if (row == 0) {
            orders.setStatus("FAILED");
            orderMapper.updateById(orders);

            return Map.of(
                    "orderId", orders.getId(),
                    "status", "FAILED"
            );
        }

        orders.setStatus("SUCCESS");
        orderMapper.updateById(orders);

        return Map.of(
                "orderId", orders.getId(),
                "status", "SUCCESS"
        );
    }
}
