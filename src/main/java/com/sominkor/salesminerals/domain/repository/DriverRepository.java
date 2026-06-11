package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Driver;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {

    Page<Driver> findByDriverNameContainingIgnoreCase(String driverName, Pageable pageable);
}