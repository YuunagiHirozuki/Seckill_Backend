package com.hirozuki.seckill_back.config;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.entity.Shops;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import com.hirozuki.seckill_back.mapper.ShopMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final ItemMapper itemMapper;
    private final ShopMapper shopMapper;

    public DataLoader(ItemMapper itemMapper, ShopMapper shopMapper) {
        this.itemMapper = itemMapper;
        this.shopMapper = shopMapper;
    }

    @Override
    public void run(String... args) throws Exception {
        if (itemMapper.selectCount(null) == 0 &&
                shopMapper.selectCount(null) == 0) {
            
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

            itemMapper.insert(i);
            shopMapper.insert(shops);
        }
    }
}
