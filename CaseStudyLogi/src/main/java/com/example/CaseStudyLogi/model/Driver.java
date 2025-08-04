package com.example.CaseStudyLogi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
public class Driver {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "driver_number")
    private Integer driverNumber;
    
    @Column(name = "driver_name")
    private String driverName;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "busy_until")
    private Integer busyUntil;
    
    public Driver() {}
    
    public Driver(Integer driverNumber) {
        this.driverNumber = driverNumber;
        this.driverName = "D" + driverNumber;
        this.status = "Available";
        this.busyUntil = 0;
    }
    
    // getters and setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Integer getDriverNumber() {
        return driverNumber;
    }
    
    public void setDriverNumber(Integer driverNumber) {
        this.driverNumber = driverNumber;
    }
    
    public String getDriverName() {
        return driverName;
    }
    
    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public Integer getBusyUntil() {
        return busyUntil;
    }
    
    public void setBusyUntil(Integer busyUntil) {
        this.busyUntil = busyUntil;
    }
    
    public boolean isAvailableAt(Integer time) {
        return time >= busyUntil;
    }
    
    public void assignOrder(Integer orderTime, Integer travelTime) {
        this.status = "Busy";
        this.busyUntil = orderTime + travelTime;
    }
} 