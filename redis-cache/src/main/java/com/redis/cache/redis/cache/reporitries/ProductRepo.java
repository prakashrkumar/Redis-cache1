package com.redis.cache.redis.cache.reporitries;

import org.springframework.data.jpa.repository.JpaRepository;

import com.redis.cache.redis.cache.entities.Product;

public interface ProductRepo extends  JpaRepository<Product,Long>{
    
}
