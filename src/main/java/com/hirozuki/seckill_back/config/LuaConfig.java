package com.hirozuki.seckill_back.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.script.RedisScript;

@Configuration
public class LuaConfig {

    @Bean
    public RedisScript<Long> seckillScript() {
        return RedisScript.of(
                new ClassPathResource("lua/seckill.lua"),
                Long.class
        );
    }
}
