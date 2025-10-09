package com.hardwarerental.payment.repository;

import com.hardwarerental.payment.model.Payment;
import com.hardwarerental.payment.model.PaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
import java.util.List;
import java.util.Optional;
 
@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Optional<Payment> findByTransactionId(String transactionId);
    Optional<Payment> findByBookingId(Long bookingId);
    List<Payment> findByPayerId(Long payerId);
    List<Payment> findByStatus(PaymentStatus status);
}