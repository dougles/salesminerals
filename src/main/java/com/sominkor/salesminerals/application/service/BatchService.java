package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.BatchMapper;
import com.sominkor.salesminerals.domain.model.Batch;
import com.sominkor.salesminerals.domain.model.Mineral;
import com.sominkor.salesminerals.domain.model.Section;
import com.sominkor.salesminerals.domain.repository.BatchRepository;
import com.sominkor.salesminerals.domain.repository.MineralRepository;
import com.sominkor.salesminerals.domain.repository.SectionRepository;
import com.sominkor.salesminerals.dto.BatchDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.sominkor.salesminerals.util.CodeUtil.generateCode;
import static com.sominkor.salesminerals.util.CodeUtil.isGeneratedCode;

@Service
public class BatchService {

    private final BatchRepository batchRepository;
    private final SectionRepository sectionRepository;
    private final BatchMapper batchMapper;
    private final MineralRepository mineralRepository;


    public BatchService(BatchRepository batchRepository, BatchMapper batchMapper, SectionRepository sectionRepository, MineralRepository mineralRepository) {
        this.batchRepository = batchRepository;
        this.batchMapper = batchMapper;
        this.sectionRepository = sectionRepository;
        this.mineralRepository = mineralRepository;
    }

    public Page<BatchDTO> getAllBatches(Pageable pageable) {
        return batchRepository.findAll(pageable).map(batchMapper::toDto);
    }

    public Page<BatchDTO> searchBatches(String name, Pageable pageable) {

        return  batchRepository.findByStockSectionCodeContainingIgnoreCase(name, pageable)
                .map(batchMapper::toDto);
    }

    public BatchDTO getBatchById(long batchId) {
        Batch batch = batchRepository.findById(batchId)
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with id: " + batchId));
        return batchMapper.toDto(batch);
    }

    @Transactional
    public BatchDTO createBatch(BatchDTO batchDTO) {
        Batch batch = batchMapper.toEntity(batchDTO);

        Section section = sectionRepository.findById(batchDTO.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with id: " + batchDTO.getSectionId()));

        if (isGeneratedCode(section.getCodeCounter(), batch.getStockSectionCode())) {
            String newCode = generateCode(section.getCodeCounter());
            batch.setStockSectionCode(newCode);
            section.setCodeCounter(newCode);
        }

        batch.setCodeCounter(batch.getStockSectionCode() + "-0");
        batch.setSection(section);

        Mineral mineral = mineralRepository.findById(batchDTO.getMineralId())
                .orElseThrow(() -> new ResourceNotFoundException("Mineral not found with id: " + batchDTO.getMineralId()));


        batch.setMineral(mineral);



        batch = batchRepository.save(batch);

        return batchMapper.toDto(batch);
    }

    @Transactional
    public BatchDTO updateBatch(long batchId, BatchDTO batchDTO) {

        Batch batch = batchMapper.toEntity(batchDTO);

        Section section = sectionRepository.findById(batchDTO.getSectionId())
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with id: " + batchDTO.getSectionId()));
        batch.setSection(section);

        Mineral mineral = mineralRepository.findById(batchDTO.getMineralId())
                .orElseThrow(() -> new ResourceNotFoundException("Mineral not found with id: " + batchDTO.getMineralId()));

        batch.setMineral(mineral);

        Batch updatedBatch = batchRepository.save(batch);

        return batchMapper.toDto(updatedBatch);
    }

    public void deleteBatch(long batchId) {
         batchRepository.deleteById(batchId);
    }

}
