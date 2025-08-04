package com.example.CaseStudyLogi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "customer_number")
    private Integer customerNumber;
    
    @Column(name = "order_time")
    private Integer orderTime;
    
    @Column(name = "travel_time")
    private Integer travelTime;
    
    @Column(name = "assigned_driver")
    private String assignedDriver;
    
    @Column(name = "status")
    private String status;
    
    public Customer() {}
    
    public Customer(Integer customerNumber, Integer orderTime, Integer travelTime) {
        this.customerNumber = customerNumber;
        this.orderTime = orderTime;
        this.travelTime = travelTime;
        this.status = "Pending";
    }
    
    // getters and setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getCustomerNumber() {
        return customerNumber;
    }
    
    public void setCustomerNumber(Integer customerNumber) {
        this.customerNumber = customerNumber;
    }
    
    public Integer getOrderTime() {
        return orderTime;
    }
    
    public void setOrderTime(Integer orderTime) {
        this.orderTime = orderTime;
    }
    
    public Integer getTravelTime() {
        return travelTime;
    }
    
    public void setTravelTime(Integer travelTime) {
        this.travelTime = travelTime;
    }
    
    public String getAssignedDriver() {
        return assignedDriver;
    }
    
    public void setAssignedDriver(String assignedDriver) {
        this.assignedDriver = assignedDriver;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        if (assignedDriver != null) {
            return "C" + customerNumber + " - " + assignedDriver;
        } else {
            return "C" + customerNumber + " - No Food :-(";
        }
    }
} 