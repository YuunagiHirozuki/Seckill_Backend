package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.service.BuyService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BuyController {

    private final BuyService buyService;

    // 构造器注入
    public BuyController(BuyService buyService) {
        this.buyService = buyService;
    }

    @PostMapping("/buy/product/{productId}")
    public String buy(@PathVariable Long productId, @RequestParam int quantity) {
        return buyService.buy(productId, quantity);
    }
}