package com.example.customerservice.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CustomerModel {

    private Long customerId;
    private String fullName;
    private String email;
    private String phone;
    private String address;
}
