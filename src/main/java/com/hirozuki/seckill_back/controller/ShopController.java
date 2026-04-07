package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.entity.Shops;
import com.hirozuki.seckill_back.mapper.ShopMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/shop")
public class ShopController {

    private final ShopMapper shopMapper;

    //构造器注入
    public ShopController(ShopMapper shopMapper) {
        this.shopMapper = shopMapper;
    }

    @GetMapping("/{id}")
    public Shops getShop(@PathVariable Long id) {
        Shops shops = shopMapper.selectById(id);

        if (shops == null) {
            throw new RuntimeException("店铺不存在");
        }

        return shops;
    }
}