package com.example.orderservice.controller;

import com.example.orderservice.forms.CreateOrderForm;
import com.example.orderservice.model.OrderModel;
import com.example.orderservice.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Order API", description = "Endpoints for managing orders")
@RestController
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping("/api/orders")
    @Operation(summary = "Create a new order (secured)")
    public ResponseEntity<OrderModel> createOrder(@Valid @RequestBody CreateOrderForm createOrderForm) {
        OrderModel orderModel = orderService.createOrder(createOrderForm);
        return ResponseEntity.status(HttpStatus.CREATED).body(orderModel);
    }

    @GetMapping("/api/orders")
    @Operation(summary = "Get all orders (secured)")
    public ResponseEntity<List<OrderModel>> getAllOrders() {
        List<OrderModel> orderModelList = orderService.getAllOrders();
        return ResponseEntity.ok(orderModelList);
    }
}
