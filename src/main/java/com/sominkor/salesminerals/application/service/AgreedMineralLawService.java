package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.AgreedMineralLawMapper;
import com.sominkor.salesminerals.domain.model.AgreedMineralLaw;
import com.sominkor.salesminerals.domain.model.Mineral;
import com.sominkor.salesminerals.domain.model.MineralLoad;
import com.sominkor.salesminerals.domain.repository.AgreedMineralLawRepository;
import com.sominkor.salesminerals.domain.repository.MineralLoadRepository;
import com.sominkor.salesminerals.domain.repository.MineralRepository;
import com.sominkor.salesminerals.dto.AgreedMineralLawDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AgreedMineralLawService {

    private final AgreedMineralLawRepository agreedMineralLawRepository;
    private final MineralLoadRepository loadRepository ;
    private final AgreedMineralLawMapper agreedMineralLawMapper;
    private final MineralRepository mineralRepository;


    public AgreedMineralLawService(AgreedMineralLawRepository agreedMineralLawRepository,
                                   AgreedMineralLawMapper agreedMineralLawMapper,
                                   MineralLoadRepository loadRepository,
                                   MineralRepository mineralRepository) {
        this.agreedMineralLawRepository = agreedMineralLawRepository;
        this.agreedMineralLawMapper = agreedMineralLawMapper;
        this.loadRepository = loadRepository;
        this.mineralRepository = mineralRepository;
    }

    public Page<AgreedMineralLawDTO> getAllAgreedMineralLawes(Pageable pageable) {

        return  agreedMineralLawRepository.findAll(pageable).map(agreedMineralLawMapper::toDto);
    }

    public Page<AgreedMineralLawDTO> searchAgreedMineralLawes(String internalCode, Pageable pageable) {

        return  agreedMineralLawRepository.findByInternalCode(internalCode, pageable)
                .map(agreedMineralLawMapper::toDto);
    }

    public AgreedMineralLawDTO getAgreedMineralLawById(Long agreedMineralLawId) {
        AgreedMineralLaw agreedMineralLaw = agreedMineralLawRepository.findById(agreedMineralLawId)
                .orElseThrow(() -> new ResourceNotFoundException("AgreedMineralLaw not found with id: " + agreedMineralLawId));
        return agreedMineralLawMapper.toDto(agreedMineralLaw);
    }

    @Transactional
    public AgreedMineralLawDTO createAgreedMineralLaw(AgreedMineralLawDTO agreedMineralLawDTO) {
        AgreedMineralLaw agreedMineralLaw = agreedMineralLawMapper.toEntity(agreedMineralLawDTO);

        MineralLoad mineralLoad = loadRepository.findById(agreedMineralLawDTO.getMineralLoadId())
                .orElseThrow(() -> new ResourceNotFoundException("Mineral load not found with id: " + agreedMineralLawDTO.getMineralLoadId()));
        agreedMineralLaw.setMineralLoad(mineralLoad);

        Mineral mineral = mineralRepository.findById(agreedMineralLawDTO.getMineralId())
                .orElseThrow(() -> new ResourceNotFoundException("Mineral not found with id: " + agreedMineralLawDTO.getMineralId()));
        agreedMineralLaw.setMineral(mineral);

        agreedMineralLaw = agreedMineralLawRepository.save(agreedMineralLaw);

        return agreedMineralLawMapper.toDto(agreedMineralLaw);
    }

    @Transactional
    public AgreedMineralLawDTO updateAgreedMineralLaw(Long agreedMineralLawId, AgreedMineralLawDTO agreedMineralLawDTO) {

        AgreedMineralLaw agreedMineralLaw = agreedMineralLawMapper.toEntity(agreedMineralLawDTO);

        MineralLoad mineralLoad = loadRepository.findById(agreedMineralLawDTO.getMineralLoadId())
                .orElseThrow(() -> new ResourceNotFoundException("Mineral load not found with id: " + agreedMineralLawDTO.getMineralLoadId()));
        agreedMineralLaw.setMineralLoad(mineralLoad);

        Mineral mineral = mineralRepository.findById(agreedMineralLawDTO.getMineralId())
                .orElseThrow(() -> new ResourceNotFoundException("Mineral not found with id: " + agreedMineralLawDTO.getMineralId()));
        agreedMineralLaw.setMineral(mineral);

        AgreedMineralLaw updatedAgreedMineralLaw = agreedMineralLawRepository.save(agreedMineralLaw);

        return agreedMineralLawMapper.toDto(updatedAgreedMineralLaw);
    }

    public void deleteAgreedMineralLaw(Long agreedMineralLawId) {
        agreedMineralLawRepository.deleteById(agreedMineralLawId);
    }
}
