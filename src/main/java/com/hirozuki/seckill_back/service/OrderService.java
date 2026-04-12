package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.entity.Orders;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import com.hirozuki.seckill_back.mapper.OrderMapper;
import com.hirozuki.seckill_back.util.OrderIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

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
    public Orders createOrder(Long userId, Long itemId, int quantity) {

        Items item = itemMapper.selectById(itemId);
        if (item == null) {
            throw new RuntimeException("商品不存在");
        }

        Orders order = new Orders();
        order.setId(OrderIdGenerator.generate());
        order.setItemId(itemId);
        order.setUserId(userId);
        order.setQuantity(quantity);
        order.setTotalPrice(quantity * item.getPrice());
        order.setCreateTime(LocalDateTime.now());
        order.setStatus("SUCCESS");

        orderMapper.insert(order);

        return order;
    }
}
//        // 原子扣库存
//        int row = itemMapper.decreaseStock(itemId, quantity);
//
//        if (row == 0) {
//            orders.setStatus("FAILED");
//            orderMapper.updateById(orders);
//
//            return Map.of(
//                    "orderId", orders.getId(),
//                    "status", "FAILED"
//            );
//        }
//
//        orders.setStatus("SUCCESS");
//        orderMapper.updateById(orders);
//
//        return Map.of(
//                "orderId", orders.getId(),
//                "status", "SUCCESS"
//        );
//    }
//}