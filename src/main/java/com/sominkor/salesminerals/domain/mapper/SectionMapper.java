package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Section;
import com.sominkor.salesminerals.dto.SectionDTO;
import org.springframework.stereotype.Component;

@Component
public class SectionMapper {

    private final StockMapper stockMapper;


    public SectionMapper(StockMapper stockMapper) {
        this.stockMapper = stockMapper;
    }

    public SectionDTO toDto(Section section) {
        SectionDTO sectionDTO = new SectionDTO();
        sectionDTO.setId(section.getId());
        sectionDTO.setName(section.getName());
        sectionDTO.setCode(section.getCode());
        sectionDTO.setLocation(section.getLocation());
        sectionDTO.setSection(section.getSection());
        sectionDTO.setCreatedAt(section.getCreatedAt());
        sectionDTO.setUpdatedAt(section.getUpdatedAt());
        sectionDTO.setCodeCounter(section.getCodeCounter());

        if (section.getStock() != null) {
            sectionDTO.setStock(stockMapper.toDto(section.getStock()));
            sectionDTO.setStockId(section.getStock().getId());
        }




        return sectionDTO;
    }

    public Section toEntity(SectionDTO sectionDTO) {
        Section section = new Section();
        section.setId(sectionDTO.getId());
        section.setName(sectionDTO.getName());
        section.setCode(sectionDTO.getCode());
        section.setLocation(sectionDTO.getLocation());
        section.setCodeCounter(sectionDTO.getCodeCounter());
        section.setSection(sectionDTO.getSection());
        section.setCreatedAt(sectionDTO.getCreatedAt());
        section.setUpdatedAt(sectionDTO.getUpdatedAt());

        return section;
    }
}