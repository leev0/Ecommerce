package com.example.orderservice.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderModel {

    private Long orderId;
    private Long customerId;
    private Double totalAmount;
    private String status;
    private LocalDateTime createdAt;
    private List<OrderItemModel> orderItemModelList;
}
