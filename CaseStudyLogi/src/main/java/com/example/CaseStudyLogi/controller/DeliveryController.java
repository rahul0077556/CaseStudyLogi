package com.example.CaseStudyLogi.controller;

import com.example.CaseStudyLogi.dto.DeliveryRequest;
import com.example.CaseStudyLogi.dto.DeliveryResponse;
import com.example.CaseStudyLogi.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/delivery")
@CrossOrigin(origins = "*")
public class DeliveryController {
    
    @Autowired
    private DeliveryService deliveryService;
    
    @PostMapping("/assign")
    public ResponseEntity<DeliveryResponse> assignDeliveries(@RequestBody DeliveryRequest request) {
        DeliveryResponse response = deliveryService.processDeliveryAssignment(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/assignments")
    public ResponseEntity<DeliveryResponse> getAssignments() {
        DeliveryResponse response = deliveryService.getDeliveryAssignments();
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/clear")
    public ResponseEntity<DeliveryResponse> clearData() {
        DeliveryResponse response = deliveryService.clearAllData();
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Service is running!");
    }
} 