package com.hirozuki.seckill_back.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequest {
    private String orderNo;
    @NotNull
    private Long userId;
    @NotNull
    private Long itemId;
    @Min(1)
    private int quantity;
}