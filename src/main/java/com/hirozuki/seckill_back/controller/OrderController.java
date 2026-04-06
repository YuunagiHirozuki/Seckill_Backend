package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.dto.OrderRequest;
import com.hirozuki.seckill_back.entity.Orders;
import com.hirozuki.seckill_back.repo.OrderRepo;
import com.hirozuki.seckill_back.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepo orderRepo;

    // 构造器注入
    public OrderController(OrderService orderService, OrderRepo orderRepo) {
        this.orderService = orderService;
        this.orderRepo = orderRepo;
    }

    @Valid
    @PostMapping("/buy")
    public Map<String, Object> buyItem(@RequestBody OrderRequest request) {
        return orderService.buy(request.getItemId(), request.getQuantity());
    }

    @GetMapping("/{id}")
    public Orders getOrder(@PathVariable String id) {
        return orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("订单不存在"));
    }
}