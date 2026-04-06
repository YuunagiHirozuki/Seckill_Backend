package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.entity.Orders;
import com.hirozuki.seckill_back.repo.ItemRepo;
import com.hirozuki.seckill_back.repo.OrderRepo;
import com.hirozuki.seckill_back.util.OrderIdGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class OrderService {

    private final ItemRepo itemRepo;
    private final OrderRepo orderRepo;

    //构造器注入
    public OrderService(ItemRepo itemRepo, OrderRepo orderRepo) {
        this.itemRepo = itemRepo;
        this.orderRepo = orderRepo;
    }

    @Transactional
    public Map<String, Object> buy(Long itemId, int quantity) {
        Long userId = 1L; // 固定用户值

        Items items = itemRepo.findById(itemId).orElseThrow(() -> new RuntimeException("商品不存在"));

        Long price = items.getPrice();

        // 创建订单
        Orders orders = new Orders();
        orders.setId(OrderIdGenerator.generate());
        orders.setItemId(itemId);
        orders.setUserId(userId);
        orders.setQuantity(quantity);
        orders.setTotalPrice(quantity * price);
        orders.setCreateTime(LocalDateTime.now());
        orders.setStatus("PENDING");
        orderRepo.save(orders);

        // 原子扣库存
        int row = itemRepo.decreaseStock(itemId, quantity);
        if (row == 0) {
            orders.setStatus("FAILED");
            orderRepo.save(orders);
            Map<String, Object> res = new HashMap<>();
            res.put("orderId", orders.getId());
            res.put("status", "FAILED");
            return res;
        }

        orders.setStatus("SUCCESS");
        orderRepo.save(orders);

        Map<String, Object> res = new HashMap<>();
        res.put("orderId", orders.getId());
        res.put("status", "SUCCESS");
        return res;
    }
}
