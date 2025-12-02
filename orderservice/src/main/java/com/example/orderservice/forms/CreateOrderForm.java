package com.example.orderservice.forms;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class CreateOrderForm {

    @NotNull
    private Long customerId;

    @NotNull
    private List<OrderItemForm> orderItemFormList;
}
