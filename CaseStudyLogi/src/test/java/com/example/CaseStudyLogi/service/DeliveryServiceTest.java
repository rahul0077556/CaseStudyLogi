package com.example.CaseStudyLogi.service;

import com.example.CaseStudyLogi.dto.DeliveryRequest;
import com.example.CaseStudyLogi.dto.DeliveryResponse;
import com.example.CaseStudyLogi.repository.CustomerRepository;
import com.example.CaseStudyLogi.repository.DriverRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DeliveryServiceTest {

    @Autowired
    private DeliveryService deliveryService;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private DriverRepository driverRepository;

    @BeforeEach
    void setUp() {
        customerRepository.deleteAll();
        driverRepository.deleteAll();
    }

    @Test
    void testExampleScenario() {
   
        DeliveryRequest request = new DeliveryRequest();
        request.setNumberOfCustomers(6);
        request.setNumberOfDrivers(2);

        List<DeliveryRequest.CustomerOrder> orders = new ArrayList<>();
        orders.add(new DeliveryRequest.CustomerOrder(1, 10));
        orders.add(new DeliveryRequest.CustomerOrder(4, 20));
        orders.add(new DeliveryRequest.CustomerOrder(15, 5));
        orders.add(new DeliveryRequest.CustomerOrder(22, 20));
        orders.add(new DeliveryRequest.CustomerOrder(24, 10));
        orders.add(new DeliveryRequest.CustomerOrder(25, 10));

        request.setOrders(orders);

        DeliveryResponse response = deliveryService.processDeliveryAssignment(request);

        assertNotNull(response);
        assertNotNull(response.getAssignments());
        assertEquals(6, response.getAssignments().size());

    
        assertEquals("C1 - D1", response.getAssignments().get(0));
        assertEquals("C2 - D2", response.getAssignments().get(1));
        assertEquals("C3 - D1", response.getAssignments().get(2));
        assertEquals("C4 - D1", response.getAssignments().get(3));
        assertEquals("C5 - D2", response.getAssignments().get(4));
        assertEquals("C6 - No Food :-(", response.getAssignments().get(5));
    }

    @Test
    void testAllDriversAvailable() {
        DeliveryRequest request = new DeliveryRequest();
        request.setNumberOfCustomers(3);
        request.setNumberOfDrivers(3);

        List<DeliveryRequest.CustomerOrder> orders = new ArrayList<>();
        orders.add(new DeliveryRequest.CustomerOrder(1, 5));
        orders.add(new DeliveryRequest.CustomerOrder(2, 5));
        orders.add(new DeliveryRequest.CustomerOrder(3, 5));

        request.setOrders(orders);

        DeliveryResponse response = deliveryService.processDeliveryAssignment(request);

        assertNotNull(response);
        assertEquals(3, response.getAssignments().size());
        assertTrue(response.getAssignments().get(0).contains("D1"));
        assertTrue(response.getAssignments().get(1).contains("D2"));
        assertTrue(response.getAssignments().get(2).contains("D3"));
    }

    @Test
    void testNoDrivers() {
        DeliveryRequest request = new DeliveryRequest();
        request.setNumberOfCustomers(2);
        request.setNumberOfDrivers(0);

        List<DeliveryRequest.CustomerOrder> orders = new ArrayList<>();
        orders.add(new DeliveryRequest.CustomerOrder(1, 5));
        orders.add(new DeliveryRequest.CustomerOrder(2, 5));

        request.setOrders(orders);

        DeliveryResponse response = deliveryService.processDeliveryAssignment(request);

        assertNotNull(response);
        assertEquals(2, response.getAssignments().size());
        assertTrue(response.getAssignments().get(0).contains("No Food :-("));
        assertTrue(response.getAssignments().get(1).contains("No Food :-("));
    }
} 