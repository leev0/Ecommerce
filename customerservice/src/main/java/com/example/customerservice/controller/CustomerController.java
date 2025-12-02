package com.example.customerservice.controller;

import com.example.customerservice.forms.CustomerRegisterForm;
import com.example.customerservice.model.CustomerModel;
import com.example.customerservice.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Customer API", description = "Endpoints for managing customers")
@RestController
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/api/customers")
    @Operation(summary = "Register a new customer")
    public ResponseEntity<CustomerModel> registerCustomer(
            @Valid @RequestBody CustomerRegisterForm customerRegisterForm) {

        CustomerModel customerModel = customerService.registerCustomer(customerRegisterForm);
        return ResponseEntity.status(HttpStatus.CREATED).body(customerModel);
    }

    @GetMapping("/api/customers")
    @Operation(summary = "Get all customers (secured)")
    public ResponseEntity<List<CustomerModel>> getAllCustomers() {
        List<CustomerModel> customerModelList = customerService.getAllCustomers();
        return ResponseEntity.ok(customerModelList);
    }

    @GetMapping("/api/customers/{customerId}")
    @Operation(summary = "Get customer by id (secured)")
    public ResponseEntity<CustomerModel> getCustomerById(
            @PathVariable Long customerId) {

        CustomerModel customerModel = customerService.getCustomerById(customerId);
        return ResponseEntity.ok(customerModel);
    }
}
