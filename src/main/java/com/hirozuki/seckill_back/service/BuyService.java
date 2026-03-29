package com.hirozuki.seckill_back.service;

import com.hirozuki.seckill_back.entity.Product;
import com.hirozuki.seckill_back.repo.ProductRepo;
import org.springframework.stereotype.Service;

@Service
public class BuyService {

    private final ProductRepo productRepo;

    //构造器注入
    public BuyService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public String buy(Long productId, int quantity) {
        Product product = productRepo.findById(productId).orElseThrow();
        if (product.getStock() <= 0) {
            return "商品无货";
        }
        product.setStock(product.getStock() - quantity);
        productRepo.save(product);
        return "购买成功";
    }
}
