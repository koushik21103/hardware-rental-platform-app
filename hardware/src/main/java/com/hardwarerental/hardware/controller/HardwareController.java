package com.hardwarerental.hardware.controller;

import com.hardwarerental.hardware.dto.HardwareRequest;
import com.hardwarerental.hardware.dto.HardwareResponse;
import com.hardwarerental.hardware.model.HardwareCategory;
import com.hardwarerental.hardware.service.HardwareService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hardware")
@CrossOrigin(origins = "*")
public class HardwareController {
    
    @Autowired
    private HardwareService hardwareService;
    
    @PostMapping
    public ResponseEntity<HardwareResponse> createHardware(
            @Valid @RequestBody HardwareRequest request) {
        return ResponseEntity.ok(hardwareService.createHardware(request));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<HardwareResponse> getHardwareById(@PathVariable Long id) {
        return ResponseEntity.ok(hardwareService.getHardwareById(id));
    }
    
    @GetMapping
    public ResponseEntity<List<HardwareResponse>> getAllHardware() {
        return ResponseEntity.ok(hardwareService.getAllHardware());
    }
    
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<HardwareResponse>> getHardwareByOwnerId(
            @PathVariable Long ownerId) {
        return ResponseEntity.ok(hardwareService.getHardwareByOwnerId(ownerId));
    }
    
    @GetMapping("/available")
    public ResponseEntity<List<HardwareResponse>> getAvailableHardware() {
        return ResponseEntity.ok(hardwareService.getAvailableHardware());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<HardwareResponse>> searchHardware(
            @RequestParam String keyword) {
        return ResponseEntity.ok(hardwareService.searchHardware(keyword));
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<HardwareResponse>> getHardwareByCategory(
            @PathVariable HardwareCategory category) {
        return ResponseEntity.ok(hardwareService.getHardwareByCategory(category));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<HardwareResponse> updateHardware(
            @PathVariable Long id,
            @Valid @RequestBody HardwareRequest request) {
        return ResponseEntity.ok(hardwareService.updateHardware(id, request));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHardware(@PathVariable Long id) {
        hardwareService.deleteHardware(id);
        return ResponseEntity.noContent().build();
    }
}
