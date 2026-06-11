package com.sominkor.salesminerals.domain.repository;


import com.sominkor.salesminerals.domain.model.Mineral;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MineralRepository extends JpaRepository<Mineral, Long> {

    Page<Mineral> findByNameContainingIgnoreCase(String name, Pageable pageable);

}