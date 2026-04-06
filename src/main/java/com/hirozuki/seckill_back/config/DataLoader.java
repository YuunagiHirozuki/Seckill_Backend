package com.hirozuki.seckill_back.config;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.entity.Shops;
import com.hirozuki.seckill_back.repo.ItemRepo;
import com.hirozuki.seckill_back.repo.ShopRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ItemRepo itemRepo;
    private final ShopRepo shopRepo;

    public DataLoader(ItemRepo itemRepo, ShopRepo shopRepo) {
        this.itemRepo = itemRepo;
        this.shopRepo = shopRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (itemRepo.count() == 0 && shopRepo.count() == 0) {
            Items i = new Items();
            i.setShop("Hirozuki");
            i.setTitle("Flora Colour");
            i.setTime(LocalDateTime.of(2026, 4, 1, 10, 0));
            i.setIntro("Flora Colour\n以花与少女为主题的插画集");
            i.setPrice(2500L);
            i.setImage("/images/1.png");
            i.setStock(300);

            Shops shops = new Shops();
            shops.setShop("Hirozuki");
            shops.setImage("/images/avt.png");

            itemRepo.save(i);
            shopRepo.save(shops);
        }
    }
}
