package com.redis.cache.redis.cache.service;

import java.time.Duration;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import com.redis.cache.redis.cache.dto.ProductResponse;
import com.redis.cache.redis.cache.entities.Product;
import com.redis.cache.redis.cache.reporitries.ProductRepo;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class NormalProductService {
    private  final ProductRepo productRepo;
private  final StringRedisTemplate redisTemplate;
private final ObjectMapper objectMapper=new ObjectMapper();

    // returning product response -->by product id->without cache->pagination
    public ProductResponse getProductById(Long id){
        log.info("Getting product by id:{}",id);
        String key="mnaual:product:" +id;
        String  cachedJson=redisTemplate.opsForValue().get(key);
        if(cachedJson !=null){
            log.info("Product found in cache:CACHE HIT");
            return objectMapper.readValue(cachedJson,ProductResponse.class);
        }
        log.info("Product not found in Cache :CACHE MISS");
        Product product=productRepo.findById(id).orElseThrow();
        var productResponse=ProductResponse.from(product);
        String json=objectMapper.writeValueAsString(productResponse);
        redisTemplate.opsForValue().set(key, json,Duration.ofMinutes(10));
    return productResponse;
    }
    
}
