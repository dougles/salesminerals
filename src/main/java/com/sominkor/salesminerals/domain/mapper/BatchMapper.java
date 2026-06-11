package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Batch;
import com.sominkor.salesminerals.dto.BatchDTO;
import org.springframework.stereotype.Component;

import java.util.Optional;



@Component
public class BatchMapper extends GenericMapper<Batch, BatchDTO > {

    private SectionMapper sectionMapper;

    private MineralMapper mineralMapper;

    public BatchMapper(SectionMapper sectionMapper, MineralMapper mineralMapper) {
        this.sectionMapper = sectionMapper;
        this.mineralMapper = mineralMapper;
    }

    @Override
    public BatchDTO toDto(Batch batch) {
        BatchDTO batchDTO = new BatchDTO();
        batchDTO.setId(batch.getId());
        batchDTO.setStockSectionCode(batch.getStockSectionCode());
        batchDTO.setCreatedAt(batch.getCreatedAt());
        batchDTO.setUpdatedAt(batch.getUpdatedAt());
        batchDTO.setCodeCounter(batch.getCodeCounter());
        batchDTO.setCreationDate(batch.getCreationDate());

        batchDTO.setEndDrying(batch.getEndDrying());
        batchDTO.setStarDrying(batch.getStarDrying());
        batchDTO.setStartProcess(batch.getStartProcess());
        batchDTO.setEndProcess(batch.getEndProcess());
        batchDTO.setStatus(batch.getStatus());
        batchDTO.setFinalLaw(batch.getFinalLaw());

        Optional.ofNullable(batch.getSection())
                .ifPresent(section -> {
                            batchDTO.setSection(sectionMapper.toDto(section));
                batchDTO.setSectionId(section.getId());
                }
                );

        Optional.ofNullable(batch.getMineral())
                .ifPresent(mineral -> {
                    batchDTO.setMineral(mineralMapper.toDto(mineral));
                    batchDTO.setMineralId(mineral.getId());
                });


        return batchDTO;
    }

    @Override
    public Batch toEntity(BatchDTO batchDTO) {
        Batch batch = new Batch();
        batch.setId(batchDTO.getId());
        batch.setStockSectionCode(batchDTO.getStockSectionCode());
        batch.setCodeCounter(batchDTO.getCodeCounter());
        batch.setCreationDate(batchDTO.getCreationDate());

        batch.setEndDrying(batchDTO.getEndDrying());
        batch.setStarDrying(batchDTO.getStarDrying());
        batch.setStartProcess(batchDTO.getStartProcess());
        batch.setEndProcess(batchDTO.getEndProcess());
        batch.setStatus(batchDTO.getStatus());
        batch.setFinalLaw(batchDTO.getFinalLaw());


        Optional.ofNullable(batchDTO.getSection())
                .ifPresent(section -> batch.setSection(sectionMapper.toEntity(section)));


        Optional.ofNullable(batchDTO.getMineral())
                .ifPresent(mineralDTO -> batch.setMineral(mineralMapper.toEntity(mineralDTO)));


        return batch;
    }

}