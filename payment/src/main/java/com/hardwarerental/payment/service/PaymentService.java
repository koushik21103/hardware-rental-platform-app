package com.hardwarerental.payment.service;

import com.hardwarerental.payment.dto.PaymentRequest;
import com.hardwarerental.payment.dto.PaymentResponse;
import com.hardwarerental.payment.model.Payment;
import com.hardwarerental.payment.model.PaymentStatus;
import com.hardwarerental.payment.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
 
@Service
@Transactional
public class PaymentService {
    
    @Autowired
    private PaymentRepository paymentRepository;
    
    public PaymentResponse initiatePayment(PaymentRequest request) {
        // Check if payment already exists for this booking
        if (paymentRepository.findByBookingId(request.getBookingId()).isPresent()) {
            throw new RuntimeException("Payment already exists for this booking");
        }
        
        String transactionId = "TXN-" + UUID.randomUUID().toString();
        
        Payment payment = new Payment();
        payment.setTransactionId(transactionId);
        payment.setBookingId(request.getBookingId());
        payment.setPayerId(request.getPayerId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setStatus(PaymentStatus.PENDING);
        payment.setCreatedAt(LocalDateTime.now());
        
        Payment savedPayment = paymentRepository.save(payment);
        return mapToResponse(savedPayment);
    }
    
    public PaymentResponse processPayment(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        if (payment.getStatus() != PaymentStatus.PENDING) {
            throw new RuntimeException("Payment already processed");
        }
        
        payment.setStatus(PaymentStatus.PROCESSING);
        paymentRepository.save(payment);
        
        // Simulate payment gateway processing
        boolean paymentSuccess = simulatePaymentGateway();
        
        if (paymentSuccess) {
            payment.setStatus(PaymentStatus.COMPLETED);
            payment.setCompletedAt(LocalDateTime.now());
            payment.setPaymentGatewayResponse("Payment successful");
        } else {
            payment.setStatus(PaymentStatus.FAILED);
            payment.setPaymentGatewayResponse("Payment failed");
        }
        
        Payment processedPayment = paymentRepository.save(payment);
        return mapToResponse(processedPayment);
    }
    
    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return mapToResponse(payment);
    }
    
    public PaymentResponse getPaymentByTransactionId(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return mapToResponse(payment);
    }
    
    public List<PaymentResponse> getPaymentsByPayerId(Long payerId) {
        return paymentRepository.findByPayerId(payerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public PaymentResponse refundPayment(String transactionId) {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        
        if (payment.getStatus() != PaymentStatus.COMPLETED) {
            throw new RuntimeException("Only completed payments can be refunded");
        }
        
        payment.setStatus(PaymentStatus.REFUNDED);
        payment.setPaymentGatewayResponse("Payment refunded");
        
        Payment refundedPayment = paymentRepository.save(payment);
        return mapToResponse(refundedPayment);
    }
    
    private boolean simulatePaymentGateway() {
        // In production, integrate with actual payment gateway (Razorpay, Stripe, etc.)
        return Math.random() > 0.1; // 90% success rate for simulation
    }
    
    private PaymentResponse mapToResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setTransactionId(payment.getTransactionId());
        response.setBookingId(payment.getBookingId());
        response.setPayerId(payment.getPayerId());
        response.setAmount(payment.getAmount());
        response.setStatus(payment.getStatus());
        response.setPaymentMethod(payment.getPaymentMethod());
        response.setCreatedAt(payment.getCreatedAt());
        response.setCompletedAt(payment.getCompletedAt());
        return response;
    }
}