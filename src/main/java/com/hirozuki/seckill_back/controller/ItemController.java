package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/item")
public class ItemController {

    private final ItemMapper itemMapper;

    //构造器注入
    public ItemController(ItemMapper itemMapper) {
        this.itemMapper = itemMapper;
    }

    @GetMapping("/{id}")
    public Items getItem(@PathVariable Long id) {
        Items items = itemMapper.selectById(id);

        if (items == null) {
            throw new RuntimeException("订单不存在");
        }

        return items;
    }
}
