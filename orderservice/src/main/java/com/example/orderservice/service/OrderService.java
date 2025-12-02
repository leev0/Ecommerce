package com.example.orderservice.service;

import com.example.orderservice.client.CustomerClient;
import com.example.orderservice.client.ProductClient;
import com.example.orderservice.dtos.CustomerModelDto;
import com.example.orderservice.dtos.ProductModelDto;
import com.example.orderservice.dtos.UpdateProductStockDto;
import com.example.orderservice.entity.Order;
import com.example.orderservice.entity.OrderItem;
import com.example.orderservice.forms.CreateOrderForm;
import com.example.orderservice.forms.OrderItemForm;
import com.example.orderservice.model.OrderItemModel;
import com.example.orderservice.model.OrderModel;
import com.example.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final CustomerClient customerClient;

    @Transactional
    public OrderModel createOrder(CreateOrderForm createOrderForm) {

        // 1. Validate customer exists (Feign → CustomerService)
        CustomerModelDto customerModelDto = customerClient.getCustomerById(createOrderForm.getCustomerId());

        if (customerModelDto == null) {
            throw new RuntimeException("Customer not found");
        }

        // 2. Validate products + calculate total + reduce stock
        List<OrderItem> orderItemList = createOrderForm.getOrderItemFormList().stream()
                .map(this::buildOrderItemAndUpdateStock)
                .collect(Collectors.toList());

        double totalAmount = orderItemList.stream()
                .mapToDouble(orderItem -> orderItem.getPrice() * orderItem.getQuantity())
                .sum();

        // 3. Create order
        Order order = Order.builder()
                .customerId(createOrderForm.getCustomerId())
                .totalAmount(totalAmount)
                .status("CREATED")
                .createdAt(LocalDateTime.now())
                .build();

        // set relation
        orderItemList.forEach(orderItem -> orderItem.setOrder(order));
        order.setOrderItemList(orderItemList);

        Order savedOrder = orderRepository.save(order);

        return toOrderModel(savedOrder);
    }

    public List<OrderModel> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::toOrderModel)
                .collect(Collectors.toList());
    }

    private OrderItem buildOrderItemAndUpdateStock(OrderItemForm orderItemForm) {
        ProductModelDto productModelDto = productClient.getProductById(orderItemForm.getProductId());

        if (productModelDto == null) {
            throw new RuntimeException("Product not found: " + orderItemForm.getProductId());
        }

        if (productModelDto.getStock() < orderItemForm.getQuantity()) {
            throw new RuntimeException("Insufficient stock for product: " + orderItemForm.getProductId());
        }

        // Update stock via Feign
        UpdateProductStockDto updateProductStockDto = new UpdateProductStockDto();
        updateProductStockDto.setStock(productModelDto.getStock() - orderItemForm.getQuantity());
        productClient.updateProductStock(orderItemForm.getProductId(), updateProductStockDto);

        return OrderItem.builder()
                .productId(orderItemForm.getProductId())
                .quantity(orderItemForm.getQuantity())
                .price(productModelDto.getPrice())
                .build();
    }

    private OrderModel toOrderModel(Order order) {
        List<OrderItemModel> orderItemModelList = order.getOrderItemList().stream()
                .map(orderItem -> OrderItemModel.builder()
                        .orderItemId(orderItem.getOrderItemId())
                        .productId(orderItem.getProductId())
                        .quantity(orderItem.getQuantity())
                        .price(orderItem.getPrice())
                        .build())
                .collect(Collectors.toList());

        return OrderModel.builder()
                .orderId(order.getOrderId())
                .customerId(order.getCustomerId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .createdAt(order.getCreatedAt())
                .orderItemModelList(orderItemModelList)
                .build();
    }
}
