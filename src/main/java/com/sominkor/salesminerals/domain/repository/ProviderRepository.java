package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Provider;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProviderRepository extends JpaRepository<Provider, Long> {


    Page<Provider> findByContactNameIgnoreCase(String name, Pageable pageable);


}