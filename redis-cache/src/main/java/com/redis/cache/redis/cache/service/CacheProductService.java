package com.redis.cache.redis.cache.service;

import org.springframework.stereotype.Service;

import com.redis.cache.redis.cache.dto.ProductResponse;
import com.redis.cache.redis.cache.reporitries.ProductRepo;

import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CacheProductService {
    private  final ProductRepo productRepo;

    // get the product by id
    @Cacheable(value = "products", key="#id")
    public  ProductResponse getProductById(Long id){
        log.info("Getting product with id :{}", id);
        var product=productRepo.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        var productResponse=ProductResponse.from(product);
        return productResponse;
    }
    
}
