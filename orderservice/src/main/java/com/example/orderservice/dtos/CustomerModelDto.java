package com.example.orderservice.dtos;

import lombok.Data;

@Data
public class CustomerModelDto {
    private Long customerId;
    private String fullName;
    private String email;
    private String phone;
    private String address;
}
