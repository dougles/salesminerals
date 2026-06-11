package com.sominkor.salesminerals.domain.repository;


import com.sominkor.salesminerals.domain.model.DumpTruck;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DumpTruckRepository extends JpaRepository<DumpTruck, Long> {

    Page<DumpTruck> findByPlateContainingIgnoreCase(String plate, Pageable pageable);
}