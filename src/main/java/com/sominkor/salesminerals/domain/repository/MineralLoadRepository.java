package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Batch;
import com.sominkor.salesminerals.domain.model.MineralLoad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MineralLoadRepository extends JpaRepository<MineralLoad, Long> {


    Page<MineralLoad> findByInternalBatchIdContainingIgnoreCase(String LoadTruckId, Pageable pageable);

    Page<MineralLoad> findAllByOrderByIdDesc(Pageable pageable);

}