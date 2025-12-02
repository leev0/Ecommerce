package com.example.customerservice.service;

import com.example.customerservice.entity.Customer;
import com.example.customerservice.forms.CustomerRegisterForm;
import com.example.customerservice.model.CustomerModel;
import com.example.customerservice.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerModel registerCustomer(CustomerRegisterForm customerRegisterForm) {
        Customer customer = Customer.builder()
                .fullName(customerRegisterForm.getFullName())
                .email(customerRegisterForm.getEmail())
                .phone(customerRegisterForm.getPhone())
                .address(customerRegisterForm.getAddress())
                .build();

        Customer savedCustomer = customerRepository.save(customer);
        return toCustomerModel(savedCustomer);
    }

    public List<CustomerModel> getAllCustomers() {
        return customerRepository.findAll().stream()
                .map(this::toCustomerModel)
                .collect(Collectors.toList());
    }

    public CustomerModel getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return toCustomerModel(customer);
    }

    private CustomerModel toCustomerModel(Customer customer) {
        return CustomerModel.builder()
                .customerId(customer.getCustomerId())
                .fullName(customer.getFullName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .build();
    }
}
