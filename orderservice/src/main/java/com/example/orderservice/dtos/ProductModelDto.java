package com.example.orderservice.dtos;

import lombok.Data;

@Data
public class ProductModelDto {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private String category;
}
