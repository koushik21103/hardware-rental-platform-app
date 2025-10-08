package com.hardwarerental.hardware.dto;

import com.hardwarerental.hardware.model.HardwareCategory;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class HardwareRequest {
    
    @NotNull(message = "Owner ID is required")
    private Long ownerId;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    @NotNull(message = "Category is required")
    private HardwareCategory category;
    
    @NotNull(message = "Daily rate is required")
    @DecimalMin(value = "0.01", message = "Daily rate must be greater than 0")
    private BigDecimal dailyRate;
    
    @NotNull(message = "Weekly rate is required")
    @DecimalMin(value = "0.01", message = "Weekly rate must be greater than 0")
    private BigDecimal weeklyRate;
    
    @NotNull(message = "Monthly rate is required")
    @DecimalMin(value = "0.01", message = "Monthly rate must be greater than 0")
    private BigDecimal monthlyRate;
    
    private String brand;
    private String model;
    private String specifications;
    private String imageUrl;
    
    @NotBlank(message = "Location is required")
    private String location;
    
    private String city;
    private String state;
    
    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private Integer quantity;
}
