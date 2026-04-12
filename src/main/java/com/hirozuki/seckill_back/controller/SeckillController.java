package com.hirozuki.seckill_back.controller;

import com.hirozuki.seckill_back.dto.OrderRequest;
import com.hirozuki.seckill_back.service.SeckillService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/seckill")
public class SeckillController {

    private final SeckillService seckillService;

    public SeckillController(SeckillService seckillService) {
        this.seckillService = seckillService;
    }

    @PostMapping("/buy")
    public Map<String, Object> seckill(@RequestBody OrderRequest request) {

        String result = seckillService.seckill(
                request.getUserId(),
                request.getItemId(),
                request.getQuantity()
        );

        return Map.of("status", result.toUpperCase());
    }
}
