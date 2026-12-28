package com.redis.cache.redis.cache.service;

import org.springframework.stereotype.Service;

import com.redis.cache.redis.cache.dto.ProductResponse;
import com.redis.cache.redis.cache.reporitries.ProductRepo;

import java.util.List;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;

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
    @Cacheable(
        value="products-category-page",
        key = "#category + ':' #page + ':' + #size"
    )
    public List<ProductResponse>listProductByCategory(
        String category,
        int page,
        int size
    ){

        // logie to get paginated data a/c to the category ,page nad  size
        return null;

    }

    // list of products
    @Cacheable(value="products")
    public List<ProductResponse>listProducts(int size,int page){
        PageRequest pr=PageRequest.of(page, page);
        return productRepo.findAll(pr).getContent().stream().map(ProductResponse::from).toList();
    }
    
}
