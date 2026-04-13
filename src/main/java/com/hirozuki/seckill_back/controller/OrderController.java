package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.entity.Orders;
import com.hirozuki.seckill_back.mapper.OrderMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderMapper orderMapper;

    // 构造器注入
    public OrderController(OrderMapper orderMapper) {
        this.orderMapper = orderMapper;
    }

    @GetMapping("/{id}")
    public Orders getOrder(@PathVariable String id) {
        Orders orders = orderMapper.selectById(id);

        if (orders == null) {
            throw new RuntimeException("订单不存在");
        }

        return orders;
    }
}