package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Discount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiscountRepository extends JpaRepository<Discount, Long> {

    Page<Discount> findByNameContainingIgnoreCase(String name, Pageable pageable);
}