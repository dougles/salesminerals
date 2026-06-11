package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.AgreedMineralLaw;
import com.sominkor.salesminerals.domain.model.Batch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AgreedMineralLawRepository extends JpaRepository<AgreedMineralLaw, Long> {

    Page<AgreedMineralLaw> findByLaboratoryCodeContainingIgnoreCase(String laboratoryCode, Pageable pageable);

    @Query("SELECT l FROM AgreedMineralLaw l JOIN l.mineralLoad ld WHERE ld.internalBatchId LIKE %:internalCode%")
    Page<AgreedMineralLaw> findByInternalCode(@Param("internalCode") String internalCode   , Pageable pageable);
}