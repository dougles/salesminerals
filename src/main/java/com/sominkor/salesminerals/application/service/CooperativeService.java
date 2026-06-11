package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.CooperativeMapper;
import com.sominkor.salesminerals.domain.model.Cooperative;
import com.sominkor.salesminerals.domain.repository.CooperativeRepository;
import com.sominkor.salesminerals.dto.CooperativeDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CooperativeService {

    private final CooperativeRepository cooperativeRepository;
    private final CooperativeMapper cooperativeMapper;

    public CooperativeService(CooperativeRepository cooperativeRepository, CooperativeMapper cooperativeMapper) {
        this.cooperativeRepository = cooperativeRepository;
        this.cooperativeMapper = cooperativeMapper;
    }

    @Transactional(readOnly = true)
    public Page<CooperativeDTO> getAllCooperatives(Pageable pageable) {
        return cooperativeRepository.findAll(pageable).map(cooperativeMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<CooperativeDTO> searchCooperatives(String name, Pageable pageable) {
        return cooperativeRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(cooperativeMapper::toDto);
    }

    @Transactional(readOnly = true)
    public CooperativeDTO getCooperativeById(long cooperativeId) {
        Cooperative cooperative = cooperativeRepository.findById(cooperativeId)
                .orElseThrow(() -> new ResourceNotFoundException("Cooperative not found with id: " + cooperativeId));
        return cooperativeMapper.toDto(cooperative);
    }

    public CooperativeDTO createCooperative(CooperativeDTO cooperativeDTO) {
        Cooperative cooperative = cooperativeMapper.toEntity(cooperativeDTO);
        cooperative = cooperativeRepository.save(cooperative);

        return cooperativeMapper.toDto(cooperative);
    }

    public CooperativeDTO updateCooperative(long cooperativeId, CooperativeDTO cooperativeDTO) {

        Cooperative cooperative = cooperativeMapper.toEntity(cooperativeDTO);

        Cooperative updatedCooperative = cooperativeRepository.save(cooperative);

        return cooperativeMapper.toDto(updatedCooperative);
    }

    public void deleteCooperative(long cooperativeId) {
         cooperativeRepository.deleteById(cooperativeId);
    }

}
