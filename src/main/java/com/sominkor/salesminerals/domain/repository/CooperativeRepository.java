package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Cooperative;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CooperativeRepository extends JpaRepository<Cooperative, Long> {

    Page<Cooperative> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
