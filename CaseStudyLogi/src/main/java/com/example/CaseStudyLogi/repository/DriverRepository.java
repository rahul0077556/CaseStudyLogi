package com.example.CaseStudyLogi.repository;

import com.example.CaseStudyLogi.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    
    List<Driver> findAllByOrderByDriverNumberAsc();
    
    List<Driver> findByDriverNumber(Integer driverNumber);
} 