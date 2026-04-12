package com.hirozuki.seckill_back.config;

import com.hirozuki.seckill_back.entity.Items;
import com.hirozuki.seckill_back.mapper.ItemMapper;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader {

    private final ItemMapper itemMapper;
    private final StringRedisTemplate redisTemplate;

    public DataLoader(ItemMapper itemMapper,
                      StringRedisTemplate redisTemplate) {
        this.itemMapper = itemMapper;
        this.redisTemplate = redisTemplate;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void init() {

        List<Items> items = itemMapper.selectList(null);

        for (Items item : items) {

            Long itemId = item.getId();

            //初始化库存
            redisTemplate.opsForValue().set(
                    "seckill:stock:" + itemId,
                    String.valueOf(item.getStock())
            );

            //初始化限购
            redisTemplate.opsForValue().set(
                    "seckill:quantity_limit:" + itemId,
                    String.valueOf(item.getQuantityLimit())

            );

            //初始化用户计数
            redisTemplate.delete("seckill:user:" + itemId);
        }
    }
}

//@Component
//public class DataLoader implements CommandLineRunner {
//
//    private final ItemMapper itemMapper;
//    private final ShopMapper shopMapper;
//
//    public DataLoader(ItemMapper itemMapper, ShopMapper shopMapper) {
//        this.itemMapper = itemMapper;
//        this.shopMapper = shopMapper;
//    }
//
//    @Override
//    public void run(String... args) throws Exception {
//        if (itemMapper.selectCount(null) == 0 &&
//                shopMapper.selectCount(null) == 0) {
//
//            Items i = new Items();
//            i.setShop("Hirozuki");
//            i.setTitle("Flora Colour");
//            i.setTime(LocalDateTime.of(2026, 4, 1, 10, 0));
//            i.setIntro("Flora Colour\n以花与少女为主题的插画集");
//            i.setPrice(2500L);
//            i.setImage("/images/1.png");
//            i.setStock(300);
//            i.setLimit(5);
//
//            Shops shops = new Shops();
//            shops.setShop("Hirozuki");
//            shops.setImage("/images/avt.png");
//
//            itemMapper.insert(i);
//            shopMapper.insert(shops);
//        }
//    }
//}
