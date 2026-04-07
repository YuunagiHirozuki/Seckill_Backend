package com.hirozuki.seckill_back;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.hirozuki.seckill_back.mapper")
public class SeckillBackApplication {

    public static void main(String[] args) {
        SpringApplication.run(SeckillBackApplication.class, args);
    }
}
