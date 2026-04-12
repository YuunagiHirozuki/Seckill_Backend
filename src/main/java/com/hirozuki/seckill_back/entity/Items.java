package com.hirozuki.seckill_back.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Items {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 自增
    private Long id;

    private String shop;
    private String title;
    private LocalDateTime time;
    private String intro;
    private Long price;
    private String image;
    private Integer stock; // 库存
    private Integer quantityLimit;
}
