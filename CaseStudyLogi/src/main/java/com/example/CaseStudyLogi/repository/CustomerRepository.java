package com.example.CaseStudyLogi.repository;

import com.example.CaseStudyLogi.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    List<Customer> findAllByOrderByOrderTimeAsc();
    
    List<Customer> findByCustomerNumber(Integer customerNumber);
} 