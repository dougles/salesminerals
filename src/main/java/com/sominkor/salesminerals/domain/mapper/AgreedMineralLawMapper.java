package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.AgreedMineralLaw;
import com.sominkor.salesminerals.domain.model.MineralLoad;
import com.sominkor.salesminerals.dto.AgreedMineralLawDTO;
import com.sominkor.salesminerals.dto.MineralLoadDTO;
import org.springframework.stereotype.Component;

@Component
public class AgreedMineralLawMapper {

    private final MineralMapper mineralMapper;

    public AgreedMineralLawMapper(MineralMapper mineralMapper) {
        this.mineralMapper = mineralMapper;
    }

    public AgreedMineralLawDTO toDto(AgreedMineralLaw mineral) {
        AgreedMineralLawDTO agreedMineralLawDTO = new AgreedMineralLawDTO();
        agreedMineralLawDTO.setId(mineral.getId());
        agreedMineralLawDTO.setProviderLaw(mineral.getProviderLaw());
        agreedMineralLawDTO.setAgreedLaw(mineral.getAgreedLaw());
        agreedMineralLawDTO.setLaboratoryLaw(mineral.getLaboratoryLaw());
        agreedMineralLawDTO.setLaboratoryCode(mineral.getLaboratoryCode());
        if (mineral.getMineralLoad() != null) {
            agreedMineralLawDTO.setMineralLoadId(mineral.getMineralLoad().getId());
            agreedMineralLawDTO.setMineralLoad(loadToDto(mineral.getMineralLoad()));
        }

        if (mineral.getMineral() != null) {
            agreedMineralLawDTO.setMineralId(mineral.getMineral().getId());
            agreedMineralLawDTO.setMineral(mineralMapper.toDto(mineral.getMineral()));
        }

        return agreedMineralLawDTO;
    }

    public AgreedMineralLaw toEntity(AgreedMineralLawDTO mineralLawDTO) {
        AgreedMineralLaw agreedMineralLaw = new AgreedMineralLaw();
        agreedMineralLaw.setId(mineralLawDTO.getId());
        agreedMineralLaw.setProviderLaw(mineralLawDTO.getProviderLaw());
        agreedMineralLaw.setAgreedLaw(mineralLawDTO.getAgreedLaw());
        agreedMineralLaw.setLaboratoryLaw(mineralLawDTO.getLaboratoryLaw());
        agreedMineralLaw.setLaboratoryCode(mineralLawDTO.getLaboratoryCode());


        return agreedMineralLaw;
    }

      private MineralLoadDTO loadToDto(MineralLoad mineralLoad) {
            MineralLoadDTO mineralLoadDTO = new MineralLoadDTO();
            mineralLoadDTO.setId(mineralLoad.getId());

            mineralLoadDTO.setBatchId(mineralLoad.getBatch().getId());
            mineralLoadDTO.setDumpTruckId(mineralLoad.getDumpTruck().getId());
            mineralLoadDTO.setTicketId(mineralLoad.getTicketId());
            mineralLoadDTO.setBatchDate(mineralLoad.getBatchDate());
            mineralLoadDTO.setGrossWeight(mineralLoad.getGrossWeight());
            mineralLoadDTO.setNetWeight(mineralLoad.getNetWeight());
            mineralLoadDTO.setDumpTruckWeight(mineralLoad.getDumpTruckWeight());
            mineralLoadDTO.setInternalBatchId(mineralLoad.getInternalBatchId());

             return  mineralLoadDTO;
    }


}