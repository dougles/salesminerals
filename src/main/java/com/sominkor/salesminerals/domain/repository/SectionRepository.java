package com.sominkor.salesminerals.domain.repository;


import com.sominkor.salesminerals.domain.model.Section;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SectionRepository extends JpaRepository<Section, Long> {

    Page<Section> findByCodeContainingIgnoreCase(String code, Pageable pageable);
}
