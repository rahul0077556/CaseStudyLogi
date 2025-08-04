package com.example.CaseStudyLogi.dto;

import java.util.List;

public class DeliveryResponse {
    
    private List<String> assignments;
    private String message;
    
    public DeliveryResponse() {}
    
    public DeliveryResponse(List<String> assignments) {
        this.assignments = assignments;
        this.message = "Success";
    }
    
    public DeliveryResponse(String message) {
        this.message = message;
    }
    
    // getters and setters
    public List<String> getAssignments() {
        return assignments;
    }
    
    public void setAssignments(List<String> assignments) {
        this.assignments = assignments;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
} 