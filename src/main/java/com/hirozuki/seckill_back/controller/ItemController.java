package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.repo.ItemRepo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/item")
public class ItemController {

    private final ItemRepo itemRepo;

    //构造器注入
    public ItemController(ItemRepo itemRepo) {
        this.itemRepo = itemRepo;
    }

    @GetMapping("/{id}")
    public Items getItem(@PathVariable Long id) {
        return itemRepo.findById(id).orElse(null);
    }
}
