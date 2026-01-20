package com.example.eCommerceBackend.controller;

import com.example.eCommerceBackend.model.Payment;
import com.example.eCommerceBackend.service.PaymentService;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/create")
    public Map<String, Object> createPayment(@RequestBody Map<String, Object> request) throws Exception {
        String orderId = (String) request.get("orderId");
        Double amount = Double.parseDouble(request.get("amount").toString());
        
        Payment payment = paymentService.createPayment(orderId, amount);

        Map<String, Object> response = new HashMap<>();
        response.put("paymentId", payment.getId());
        response.put("orderId", payment.getOrderId());
        response.put("razorpayOrderId", payment.getRazorpayOrderId());
        response.put("amount", payment.getAmount());
        response.put("status", payment.getStatus());
        return response;
    }
}
