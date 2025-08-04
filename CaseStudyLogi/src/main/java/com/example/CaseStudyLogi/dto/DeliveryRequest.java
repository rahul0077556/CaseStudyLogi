package com.example.CaseStudyLogi.dto;

import java.util.List;

public class DeliveryRequest {
    
    private Integer numberOfCustomers;
    private Integer numberOfDrivers;
    private List<CustomerOrder> orders;
    
    public DeliveryRequest() {}
    
    public DeliveryRequest(Integer numberOfCustomers, Integer numberOfDrivers, List<CustomerOrder> orders) {
        this.numberOfCustomers = numberOfCustomers;
        this.numberOfDrivers = numberOfDrivers;
        this.orders = orders;
    }
    
    // getters and setters
    public Integer getNumberOfCustomers() {
        return numberOfCustomers;
    }
    
    public void setNumberOfCustomers(Integer numberOfCustomers) {
        this.numberOfCustomers = numberOfCustomers;
    }
    
    public Integer getNumberOfDrivers() {
        return numberOfDrivers;
    }
    
    public void setNumberOfDrivers(Integer numberOfDrivers) {
        this.numberOfDrivers = numberOfDrivers;
    }
    
    public List<CustomerOrder> getOrders() {
        return orders;
    }
    
    public void setOrders(List<CustomerOrder> orders) {
        this.orders = orders;
    }
    
    public static class CustomerOrder {
        private Integer orderTime;
        private Integer travelTime;
        
        public CustomerOrder() {}
        
        public CustomerOrder(Integer orderTime, Integer travelTime) {
            this.orderTime = orderTime;
            this.travelTime = travelTime;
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
    }
} 