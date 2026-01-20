package com.example.eCommerceBackend.controller;

import com.example.eCommerceBackend.service.PaymentService;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.Map;

@RestController
@RequestMapping("/api/webhooks")
@RequiredArgsConstructor
public class PaymentWebhookController {
    private final PaymentService paymentService;

    @PostMapping("/payment")
    public void handlePaymentWebhook(@RequestBody Map<String, Object> payload) {
        // Logic to extract razorpay_order_id and status from payload
        // This is a simplified extraction based on typical Razorpay patterns
        // We assume structure: { "payload": { "payment": { "entity": { "order_id": "...", "status": "captured" } } } }
        
        try {
           Map<String, Object> payloadMap = (Map<String, Object>) payload.get("payload");
           Map<String, Object> paymentMap = (Map<String, Object>) payloadMap.get("payment");
           Map<String, Object> entityMap = (Map<String, Object>) paymentMap.get("entity");
           
           String razorpayOrderId = (String) entityMap.get("order_id");
           String status = (String) entityMap.get("status");
           
           if ("captured".equals(status)) {
               paymentService.updatePaymentStatus(razorpayOrderId, "SUCCESS");
           }
        } catch (Exception e) {
            // Ignore parse errors for assignment
        }
    }
}
