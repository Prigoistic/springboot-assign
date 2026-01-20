package com.example.eCommerceBackend.service;

import com.example.eCommerceBackend.model.Order;
import com.example.eCommerceBackend.model.Payment;
import com.example.eCommerceBackend.repository.OrderRepository;
import com.example.eCommerceBackend.repository.PaymentRepository;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import java.time.Instant;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService {
    @Value("${razorpay.key_id:key}")
    private String keyId;

    @Value("${razorpay.key_secret:secret}")
    private String keySecret;

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public Payment createPayment(String orderId, Double amount) throws Exception {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Mocking Razorpay call for demo purposes
        String razorpayOrderId = "order_" + java.util.UUID.randomUUID().toString().substring(0, 10);
        // RazorpayClient razorpay = new RazorpayClient(keyId, keySecret);
        // JSONObject orderRequest = new JSONObject();
        // orderRequest.put("amount", (int) (amount * 100));
        // orderRequest.put("currency", "INR");
        // orderRequest.put("receipt", orderId);
        // com.razorpay.Order razorpayOrder = razorpay.orders.create(orderRequest);
        // String razorpayOrderId = razorpayOrder.get("id");

        Payment payment = new Payment();
        payment.setOrderId(orderId);
        payment.setAmount(amount);
        payment.setStatus("PENDING");
        payment.setRazorpayOrderId(razorpayOrderId);
        payment.setCreatedAt(Instant.now());
        
        return paymentRepository.save(payment);
    }

    public void updatePaymentStatus(String razorpayOrderId, String status) {
        Optional<Payment> paymentOpt = paymentRepository.findByRazorpayOrderId(razorpayOrderId);
        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            payment.setStatus(status);
            paymentRepository.save(payment);

            if ("SUCCESS".equals(status)) {
                 Order order = orderRepository.findById(payment.getOrderId()).orElse(null);
                 if (order != null) {
                     order.setStatus("PAID");
                     orderRepository.save(order);
                 }
            }
        }
    }
}
