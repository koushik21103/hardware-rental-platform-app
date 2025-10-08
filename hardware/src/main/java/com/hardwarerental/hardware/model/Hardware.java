package com.hardwarerental.hardware.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "hardware")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Hardware {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private Long ownerId;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 2000)
    private String description;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HardwareCategory category;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyRate;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal weeklyRate;
    
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monthlyRate;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private HardwareStatus status = HardwareStatus.AVAILABLE;
    
    private String brand;
    private String model;
    private String specifications;
    private String imageUrl;
    
    @Column(nullable = false)
    private String location;
    
    private String city;
    private String state;
    
    @Column(nullable = false)
    private Integer quantity = 1;
    
    @Column(nullable = false)
    private Integer availableQuantity = 1;
    
    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    private LocalDateTime updatedAt;
}
