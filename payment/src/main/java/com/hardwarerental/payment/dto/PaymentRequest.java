package com.hardwarerental.payment.dto;


import com.hardwarerental.payment.model.PaymentMethod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentRequest {
   
   @NotNull(message = "Booking ID is required")
   private Long bookingId;
   
   @NotNull(message = "Payer ID is required")
   private Long payerId;
   
   @NotNull(message = "Amount is required")
   @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
   private BigDecimal amount;
   
   @NotNull(message = "Payment method is required")
   private PaymentMethod paymentMethod;
}