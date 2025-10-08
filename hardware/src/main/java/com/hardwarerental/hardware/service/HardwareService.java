package com.hardwarerental.hardware.service;

import com.hardwarerental.hardware.dto.HardwareRequest;
import com.hardwarerental.hardware.dto.HardwareResponse;
import com.hardwarerental.hardware.model.Hardware;
import com.hardwarerental.hardware.model.HardwareCategory;
import com.hardwarerental.hardware.model.HardwareStatus;
import com.hardwarerental.hardware.repository.HardwareRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class HardwareService {
    
    @Autowired
    private HardwareRepository hardwareRepository;
    
    public HardwareResponse createHardware(HardwareRequest request) {
        Hardware hardware = new Hardware();
        hardware.setOwnerId(request.getOwnerId());
        hardware.setTitle(request.getTitle());
        hardware.setDescription(request.getDescription());
        hardware.setCategory(request.getCategory());
        hardware.setDailyRate(request.getDailyRate());
        hardware.setWeeklyRate(request.getWeeklyRate());
        hardware.setMonthlyRate(request.getMonthlyRate());
        hardware.setBrand(request.getBrand());
        hardware.setModel(request.getModel());
        hardware.setSpecifications(request.getSpecifications());
        hardware.setImageUrl(request.getImageUrl());
        hardware.setLocation(request.getLocation());
        hardware.setCity(request.getCity());
        hardware.setState(request.getState());
        hardware.setQuantity(request.getQuantity());
        hardware.setAvailableQuantity(request.getQuantity());
        hardware.setStatus(HardwareStatus.AVAILABLE);
        hardware.setCreatedAt(LocalDateTime.now());
        
        Hardware savedHardware = hardwareRepository.save(hardware);
        return mapToResponse(savedHardware);
    }
    
    public HardwareResponse getHardwareById(Long id) {
        Hardware hardware = hardwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hardware not found"));
        return mapToResponse(hardware);
    }
    
    public List<HardwareResponse> getAllHardware() {
        return hardwareRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<HardwareResponse> getHardwareByOwnerId(Long ownerId) {
        return hardwareRepository.findByOwnerId(ownerId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<HardwareResponse> getAvailableHardware() {
        return hardwareRepository.findByStatus(HardwareStatus.AVAILABLE).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<HardwareResponse> searchHardware(String keyword) {
        return hardwareRepository.findByTitleContainingIgnoreCase(keyword).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<HardwareResponse> getHardwareByCategory(HardwareCategory category) {
        return hardwareRepository.findByCategory(category).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public HardwareResponse updateHardware(Long id, HardwareRequest request) {
        Hardware hardware = hardwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hardware not found"));
        
        hardware.setTitle(request.getTitle());
        hardware.setDescription(request.getDescription());
        hardware.setCategory(request.getCategory());
        hardware.setDailyRate(request.getDailyRate());
        hardware.setWeeklyRate(request.getWeeklyRate());
        hardware.setMonthlyRate(request.getMonthlyRate());
        hardware.setBrand(request.getBrand());
        hardware.setModel(request.getModel());
        hardware.setSpecifications(request.getSpecifications());
        hardware.setImageUrl(request.getImageUrl());
        hardware.setLocation(request.getLocation());
        hardware.setCity(request.getCity());
        hardware.setState(request.getState());
        hardware.setUpdatedAt(LocalDateTime.now());
        
        Hardware updatedHardware = hardwareRepository.save(hardware);
        return mapToResponse(updatedHardware);
    }
    
    public void deleteHardware(Long id) {
        hardwareRepository.deleteById(id);
    }
    
    public void updateHardwareAvailability(Long id, Integer quantityChange) {
        Hardware hardware = hardwareRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Hardware not found"));
        
        int newAvailable = hardware.getAvailableQuantity() + quantityChange;
        if (newAvailable < 0 || newAvailable > hardware.getQuantity()) {
            throw new RuntimeException("Invalid quantity");
        }
        
        hardware.setAvailableQuantity(newAvailable);
        if (newAvailable == 0) {
            hardware.setStatus(HardwareStatus.RENTED);
        } else {
            hardware.setStatus(HardwareStatus.AVAILABLE);
        }
        
        hardwareRepository.save(hardware);
    }
    
    private HardwareResponse mapToResponse(Hardware hardware) {
        HardwareResponse response = new HardwareResponse();
        response.setId(hardware.getId());
        response.setOwnerId(hardware.getOwnerId());
        response.setTitle(hardware.getTitle());
        response.setDescription(hardware.getDescription());
        response.setCategory(hardware.getCategory());
        response.setDailyRate(hardware.getDailyRate());
        response.setWeeklyRate(hardware.getWeeklyRate());
        response.setMonthlyRate(hardware.getMonthlyRate());
        response.setStatus(hardware.getStatus());
        response.setBrand(hardware.getBrand());
        response.setModel(hardware.getModel());
        response.setSpecifications(hardware.getSpecifications());
        response.setImageUrl(hardware.getImageUrl());
        response.setLocation(hardware.getLocation());
        response.setCity(hardware.getCity());
        response.setState(hardware.getState());
        response.setQuantity(hardware.getQuantity());
        response.setAvailableQuantity(hardware.getAvailableQuantity());
        response.setCreatedAt(hardware.getCreatedAt());
        return response;
    }
}
