package com.hirozuki.seckill_back.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import lombok.Data;

@Data
public class Shops {

    @TableId(type = IdType.AUTO) // 自增
    private Long id;

    private String shop;
    private String image;
}
