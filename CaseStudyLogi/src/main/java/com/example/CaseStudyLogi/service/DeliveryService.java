package com.example.CaseStudyLogi.service;

import com.example.CaseStudyLogi.dto.DeliveryRequest;
import com.example.CaseStudyLogi.dto.DeliveryResponse;
import com.example.CaseStudyLogi.model.Customer;
import com.example.CaseStudyLogi.model.Driver;
import com.example.CaseStudyLogi.repository.CustomerRepository;
import com.example.CaseStudyLogi.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DeliveryService {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Autowired
    private DriverRepository driverRepository;
    
    public DeliveryResponse processDeliveryAssignment(DeliveryRequest request) {
        try {
          
            customerRepository.deleteAll();
            driverRepository.deleteAll();
            
            List<Driver> drivers = new ArrayList<>();
            for (int i = 1; i <= request.getNumberOfDrivers(); i++) {
                Driver driver = new Driver(i);
                drivers.add(driverRepository.save(driver));
            }
 
            List<Customer> customers = new ArrayList<>();
            for (int i = 0; i < request.getOrders().size(); i++) {
                DeliveryRequest.CustomerOrder order = request.getOrders().get(i);
                Customer customer = new Customer(i + 1, order.getOrderTime(), order.getTravelTime());
                customers.add(customer);
            }
            
            customers.sort((c1, c2) -> c1.getOrderTime().compareTo(c2.getOrderTime()));

            List<String> results = new ArrayList<>();
            for (Customer customer : customers) {
                String result = assignDriver(customer, drivers);
                results.add(result);
                customerRepository.save(customer);
            }
            
            return new DeliveryResponse(results);
            
        } catch (Exception e) {
            return new DeliveryResponse("Error: " + e.getMessage());
        }
    }
    
    private String assignDriver(Customer customer, List<Driver> drivers) {

        for (Driver driver : drivers) {
            if (driver.isAvailableAt(customer.getOrderTime())) {
                // assign this driver
                customer.setAssignedDriver(driver.getDriverName());
                customer.setStatus("Assigned");
                driver.assignOrder(customer.getOrderTime(), customer.getTravelTime());
                driverRepository.save(driver);
                return "C" + customer.getCustomerNumber() + " - " + driver.getDriverName();
            }
        }

        customer.setStatus("No Driver Available");
        return "C" + customer.getCustomerNumber() + " - No Food :-(";
    }
    
    public DeliveryResponse getDeliveryAssignments() {
        try {
            List<Customer> customers = customerRepository.findAllByOrderByOrderTimeAsc();
            List<String> results = new ArrayList<>();
            
            for (Customer customer : customers) {
                results.add(customer.toString());
            }
            
            return new DeliveryResponse(results);
        } catch (Exception e) {
            return new DeliveryResponse("Error getting assignments: " + e.getMessage());
        }
    }
    
    public DeliveryResponse clearAllData() {
        try {
            customerRepository.deleteAll();
            driverRepository.deleteAll();
            return new DeliveryResponse("Data cleared successfully");
        } catch (Exception e) {
            return new DeliveryResponse("Error clearing data: " + e.getMessage());
        }
    }
} 