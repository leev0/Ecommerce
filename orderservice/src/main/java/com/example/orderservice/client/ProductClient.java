package com.example.orderservice.client;

import com.example.orderservice.config.FeignClientConfig;
import com.example.orderservice.dtos.ProductModelDto;
import com.example.orderservice.dtos.UpdateProductStockDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "product-service",
        configuration = FeignClientConfig.class)
public interface ProductClient {

    @GetMapping("/api/products/{productId}")
    ProductModelDto getProductById(@PathVariable Long productId);

    @PutMapping("/api/products/{productId}/stock")
    ProductModelDto updateProductStock(
            @PathVariable Long productId,
            @RequestBody UpdateProductStockDto updateProductStockDto);
}
