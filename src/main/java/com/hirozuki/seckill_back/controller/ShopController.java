package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.entity.Shops;
import com.hirozuki.seckill_back.repo.ShopRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shop")
public class ShopController {

    private final ShopRepo shopRepo;

    //构造器注入
    public ShopController(ShopRepo shopRepo) {
        this.shopRepo = shopRepo;
    }

    @GetMapping("/{id}")
    public Shops getShop(@PathVariable Long id) {
        return shopRepo.findById(id).orElse(null);
    }
}