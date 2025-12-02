package com.example.productservice.model;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class ProductModel implements Serializable {

    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private String category;
}
