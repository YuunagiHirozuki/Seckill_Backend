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
    private String orderNo;
    private Long userId;
    private Long itemId;
    private Integer quantity; // 购买数量
    private Long totalPrice; // 总价
    private String status; // SUCCESS / FAILED
    private LocalDateTime createTime;
}
