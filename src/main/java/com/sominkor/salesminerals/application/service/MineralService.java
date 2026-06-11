package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.MineralMapper;
import com.sominkor.salesminerals.domain.model.Mineral;
import com.sominkor.salesminerals.domain.repository.MineralRepository;
import com.sominkor.salesminerals.dto.MineralDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MineralService {

    private final MineralRepository mineralRepository;
    private final MineralMapper mineralMapper;

    public MineralService(MineralRepository mineralRepository, MineralMapper mineralMapper) {
        this.mineralRepository = mineralRepository;
        this.mineralMapper = mineralMapper;
    }

    @Transactional(readOnly = true)
    public Page<MineralDTO> getAllMinerals(Pageable pageable) {
        return mineralRepository.findAll(pageable).map(mineralMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<MineralDTO> searchMinerals(String name, Pageable pageable) {
        return mineralRepository.findByNameContainingIgnoreCase(name, pageable)
                .map(mineralMapper::toDto);
    }

    @Transactional(readOnly = true)
    public MineralDTO getMineralById(long batchId) {
        Mineral mineral = mineralRepository.findById(batchId)
                .orElseThrow(() -> new ResourceNotFoundException("Mineral not found with id: " + batchId));
        return mineralMapper.toDto(mineral);
    }

    public MineralDTO createMineral(MineralDTO batchDTO) {
        Mineral batch = mineralMapper.toEntity(batchDTO);

        batch = mineralRepository.save(batch);

        return mineralMapper.toDto(batch);
    }

    public MineralDTO updateMineral(long batchId, MineralDTO batchDTO) {

        Mineral batch = mineralMapper.toEntity(batchDTO);

        Mineral updatedMineral = mineralRepository.save(batch);

        return mineralMapper.toDto(updatedMineral);
    }

    public void deleteMineral(Long batchId) {
         mineralRepository.deleteById(batchId);
    }

}
