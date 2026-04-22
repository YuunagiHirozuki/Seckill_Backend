package com.hirozuki.seckill_back.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Items {

    @TableId(type = IdType.AUTO) // 自增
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
