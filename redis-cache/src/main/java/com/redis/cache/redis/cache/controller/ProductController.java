package com.redis.cache.redis.cache.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.redis.cache.redis.cache.dto.ProductResponse;
import com.redis.cache.redis.cache.service.CacheProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private  final CacheProductService cacheProductService;
    // get product by id
    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable("id")  Long id){
      return  cacheProductService.getProductById(id) ; 
    }
    
}
