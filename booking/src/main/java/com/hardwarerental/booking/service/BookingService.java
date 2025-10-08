package com.hardwarerental.booking.service;


import com.hardwarerental.booking.dto.BookingRequest;
import com.hardwarerental.booking.dto.BookingResponse;
import com.hardwarerental.booking.model.Booking;
import com.hardwarerental.booking.model.BookingStatus;
import com.hardwarerental.booking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Value("${hardware.service.url}")
    private String hardwareServiceUrl;
    
    @Value("${platform.commission.rate}")
    private Double commissionRate;
    
    public BookingResponse createBooking(BookingRequest request) {
        // Validate dates
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new RuntimeException("End date must be after start date");
        }
        
        // Get hardware details from Hardware Service
        Map<String, Object> hardwareData = restTemplate.getForObject(
            hardwareServiceUrl + "/" + request.getHardwareId(),
            Map.class
        );
        
        if (hardwareData == null) {
            throw new RuntimeException("Hardware not found");
        }
        
        Long ownerId = ((Number) hardwareData.get("ownerId")).longValue();
        BigDecimal dailyRate = new BigDecimal(hardwareData.get("dailyRate").toString());
        
        // Calculate rental duration and total amount
        long days = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate());
        if (days == 0) days = 1;
        
        BigDecimal totalAmount = dailyRate.multiply(BigDecimal.valueOf(days))
                .multiply(BigDecimal.valueOf(request.getQuantity()));
        
        // Calculate commission
        BigDecimal commission = totalAmount.multiply(BigDecimal.valueOf(commissionRate))
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal ownerAmount = totalAmount.subtract(commission);
        
        Booking booking = new Booking();
        booking.setHardwareId(request.getHardwareId());
        booking.setRenterId(request.getRenterId());
        booking.setOwnerId(ownerId);
        booking.setStartDate(request.getStartDate());
        booking.setEndDate(request.getEndDate());
        booking.setQuantity(request.getQuantity());
        booking.setTotalAmount(totalAmount);
        booking.setPlatformCommission(commission);
        booking.setOwnerAmount(ownerAmount);
        booking.setStatus(BookingStatus.PENDING);
        booking.setNotes(request.getNotes());
        booking.setCreatedAt(LocalDateTime.now());
        
        Booking savedBooking = bookingRepository.save(booking);
        return mapToResponse(savedBooking);
    }
    
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToResponse(booking);
    }
    
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<BookingResponse> getBookingsByRenterId(Long renterId) {
        return bookingRepository.findByRenterId(renterId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<BookingResponse> getBookingsByOwnerId(Long ownerId) {
        return bookingRepository.findByOwnerId(ownerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public BookingResponse updateBookingStatus(Long id, BookingStatus status) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        booking.setStatus(status);
        booking.setUpdatedAt(LocalDateTime.now());
        
        Booking updatedBooking = bookingRepository.save(booking);
        return mapToResponse(updatedBooking);
    }
    
    public BookingResponse cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        if (booking.getStatus() == BookingStatus.COMPLETED) {
            throw new RuntimeException("Cannot cancel completed booking");
        }
        
        booking.setStatus(BookingStatus.CANCELLED);
        booking.setUpdatedAt(LocalDateTime.now());
        
        Booking cancelledBooking = bookingRepository.save(booking);
        return mapToResponse(cancelledBooking);
    }
    
    private BookingResponse mapToResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setId(booking.getId());
        response.setHardwareId(booking.getHardwareId());
        response.setRenterId(booking.getRenterId());
        response.setOwnerId(booking.getOwnerId());
        response.setStartDate(booking.getStartDate());
        response.setEndDate(booking.getEndDate());
        response.setQuantity(booking.getQuantity());
        response.setTotalAmount(booking.getTotalAmount());
        response.setPlatformCommission(booking.getPlatformCommission());
        response.setOwnerAmount(booking.getOwnerAmount());
        response.setStatus(booking.getStatus());
        response.setNotes(booking.getNotes());
        response.setCreatedAt(booking.getCreatedAt());
        return response;
    }
}
