package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Stock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {

    Page<Stock> findByNameContainingIgnoreCase(String name, Pageable pageable);
}