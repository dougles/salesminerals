package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Mineral;
import com.sominkor.salesminerals.dto.MineralDTO;
import org.springframework.stereotype.Component;

@Component
public class MineralMapper {

    public MineralDTO toDto(Mineral mineral) {
        MineralDTO mineralDTO = new MineralDTO();

        mineralDTO.setId(mineral.getId());
        mineralDTO.setName(mineral.getName());
        mineralDTO.setAbbreviation(mineral.getAbbreviation());

        return mineralDTO;
    }

    public Mineral toEntity(MineralDTO mineralDTO) {
        Mineral mineral = new Mineral();

        mineral.setId(mineralDTO.getId());
        mineral.setName(mineralDTO.getName());
        mineral.setAbbreviation(mineralDTO.getAbbreviation());

        return mineral;
    }
}