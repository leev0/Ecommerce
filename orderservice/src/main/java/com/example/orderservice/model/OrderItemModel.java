package com.example.orderservice.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderItemModel {

    private Long orderItemId;
    private Long productId;
    private Integer quantity;
    private Double price;
}
