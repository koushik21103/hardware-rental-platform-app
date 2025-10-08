package com.hardwarerental.booking.dto;

import com.hardwarerental.booking.model.BookingStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingResponse {
    private Long id;
    private Long hardwareId;
    private Long renterId;
    private Long ownerId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer quantity;
    private BigDecimal totalAmount;
    private BigDecimal platformCommission;
    private BigDecimal ownerAmount;
    private BookingStatus status;
    private String notes;
    private LocalDateTime createdAt;
}
