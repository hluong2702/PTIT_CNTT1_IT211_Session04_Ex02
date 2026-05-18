package org.example.ptit_cntt1_it211_session04_ex2.controller;

import org.example.ptit_cntt1_it211_session04_ex2.model.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order orderRequest) {

        // Server tự sinh orderId bằng UUID
        String generatedId = UUID.randomUUID().toString();

        // Tạo Order hoàn chỉnh từ dữ liệu client + id vừa sinh
        Order savedOrder = new Order(
                generatedId,
                orderRequest.getCustomerName(),
                orderRequest.getAddress(),
                orderRequest.getProductId(),
                orderRequest.getQuantity()
        );

        // 201 Created – chuẩn HTTP khi tạo resource thành công
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }
}