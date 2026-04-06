package com.hirozuki.seckill_back.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Orders {
    @Id
    private String id;
    private Long itemId;
    private Long userId;
    private Integer quantity; // 购买数量
    private Long totalPrice; // 总价
    private String status; // SUCCESS / FAILED
    private LocalDateTime createTime;
}
