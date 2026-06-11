package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Batch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BatchRepository extends JpaRepository<Batch, Long> {

    Page<Batch> findByStockSectionCodeContainingIgnoreCase(String code, Pageable pageable);
}
