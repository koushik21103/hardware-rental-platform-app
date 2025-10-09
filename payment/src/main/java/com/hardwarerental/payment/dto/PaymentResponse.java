package com.hardwarerental.payment.dto;

import com.hardwarerental.payment.model.PaymentMethod;
import com.hardwarerental.payment.model.PaymentStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
 
@Data
public class PaymentResponse {
    private Long id;
    private String transactionId;
    private Long bookingId;
    private Long payerId;
    private BigDecimal amount;
    private PaymentStatus status;
    private PaymentMethod paymentMethod;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}