package com.example.eCommerceBackend.controller;

import com.example.eCommerceBackend.model.Order;
import com.example.eCommerceBackend.model.OrderItem;
import com.example.eCommerceBackend.model.Payment;
import com.example.eCommerceBackend.service.OrderService;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public Map<String, Object> createOrder(@RequestBody Map<String, String> request) {
        String userId = request.get("userId");
        Order order = orderService.createOrder(userId);
        List<OrderItem> items = orderService.getOrderItems(order.getId());

        Map<String, Object> response = new HashMap<>();
        response.put("id", order.getId());
        response.put("userId", order.getUserId());
        response.put("totalAmount", order.getTotalAmount());
        response.put("status", order.getStatus());
        response.put("items", items);
        return response;
    }

    @GetMapping("/{orderId}")
    public Map<String, Object> getOrder(@PathVariable String orderId) {
        Order order = orderService.getOrder(orderId);
        List<OrderItem> items = orderService.getOrderItems(orderId);
        Payment payment = orderService.getOrderPayment(orderId).orElse(null);

        Map<String, Object> response = new HashMap<>();
        response.put("id", order.getId());
        response.put("userId", order.getUserId());
        response.put("totalAmount", order.getTotalAmount());
        response.put("status", order.getStatus());
        if (payment != null) {
            Map<String, Object> paymentInfo = new HashMap<>();
            paymentInfo.put("id", payment.getId());
            paymentInfo.put("status", payment.getStatus());
            paymentInfo.put("amount", payment.getAmount());
            response.put("payment", paymentInfo);
        }
        response.put("items", items);
        return response;
    }
}
