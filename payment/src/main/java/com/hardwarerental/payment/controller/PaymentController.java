package com.hardwarerental.payment.controller;

import com.hardwarerental.payment.dto.PaymentRequest;
import com.hardwarerental.payment.dto.PaymentResponse;
import com.hardwarerental.payment.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/initiate")
    public ResponseEntity<PaymentResponse> initiatePayment(
            @Valid @RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.initiatePayment(request));
    }
    
    @PostMapping("/process/{transactionId}")
    public ResponseEntity<PaymentResponse> processPayment(
            @PathVariable String transactionId) {
        return ResponseEntity.ok(paymentService.processPayment(transactionId));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PaymentResponse> getPaymentById(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getPaymentById(id));
    }
    
    @GetMapping("/transaction/{transactionId}")
    public ResponseEntity<PaymentResponse> getPaymentByTransactionId(
            @PathVariable String transactionId) {
        return ResponseEntity.ok(paymentService.getPaymentByTransactionId(transactionId));
    }
    
    @GetMapping("/payer/{payerId}")
    public ResponseEntity<List<PaymentResponse>> getPaymentsByPayerId(
            @PathVariable Long payerId) {
        return ResponseEntity.ok(paymentService.getPaymentsByPayerId(payerId));
    }
    
    @PostMapping("/refund/{transactionId}")
    public ResponseEntity<PaymentResponse> refundPayment(
            @PathVariable String transactionId) {
        return ResponseEntity.ok(paymentService.refundPayment(transactionId));
    }
}