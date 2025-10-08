package com.hardwarerental.hardware.dto;


import com.hardwarerental.hardware.model.HardwareCategory;
import com.hardwarerental.hardware.model.HardwareStatus;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class HardwareResponse {
    private Long id;
    private Long ownerId;
    private String title;
    private String description;
    private HardwareCategory category;
    private BigDecimal dailyRate;
    private BigDecimal weeklyRate;
    private BigDecimal monthlyRate;
    private HardwareStatus status;
    private String brand;
    private String model;
    private String specifications;
    private String imageUrl;
    private String location;
    private String city;
    private String state;
    private Integer quantity;
    private Integer availableQuantity;
    private LocalDateTime createdAt;
}
