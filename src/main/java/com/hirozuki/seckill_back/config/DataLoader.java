package com.hirozuki.seckill_back.config;

import com.hirozuki.seckill_back.entity.Product;
import com.hirozuki.seckill_back.entity.Shop;
import com.hirozuki.seckill_back.repo.ProductRepo;
import com.hirozuki.seckill_back.repo.ShopRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepo productRepo;
    private final ShopRepo shopRepo;

    public DataLoader(ProductRepo productRepo, ShopRepo shopRepo) {
        this.productRepo = productRepo;
        this.shopRepo = shopRepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepo.count() == 0 && shopRepo.count() == 0) {
            Product p = new Product();
            p.setShop("Hirozuki");
            p.setTitle("Flora Colour");
            p.setTime(LocalDateTime.of(2026, 4, 1, 10, 0));
            p.setIntro("Flora Colour\n以花与美少女为主题的插画集");
            p.setPrice(25);
            p.setImage("/images/1.png");
            p.setStock(300);

            Shop shop = new Shop();
            shop.setShop("Hirozuki");
            shop.setImage("/images/avt.png");

            productRepo.save(p);
            shopRepo.save(shop);
        }
    }
}
