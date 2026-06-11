package com.sominkor.salesminerals.domain.mapper;


import com.sominkor.salesminerals.domain.model.Mineral;
import com.sominkor.salesminerals.domain.model.MineralLoad;
import com.sominkor.salesminerals.dto.MineralLoadDTO;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MineralLoadMapper {

    private final BatchMapper batchMapper;
    private final DumpTruckMapper dumpTruckMapper;
    private final AgreedMineralLawMapper agreedMineralLawMapper;
    private final ProviderMapper providerMapper;
    private  final DriverMapper driverMapper;
    private final CooperativeMapper cooperativeMapper;

    public MineralLoadMapper(BatchMapper batchMapper, DumpTruckMapper dumpTruckMapper, AgreedMineralLawMapper agreedMineralLawMapper, ProviderMapper providerMapper, DriverMapper driverMapper, CooperativeMapper cooperativeMapper) {
        this.batchMapper = batchMapper;
        this.dumpTruckMapper = dumpTruckMapper;
        this.agreedMineralLawMapper = agreedMineralLawMapper;
        this.providerMapper = providerMapper;
        this.driverMapper = driverMapper;
        this.cooperativeMapper = cooperativeMapper;

    }

    public MineralLoadDTO toDto(MineralLoad mineralLoad) {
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


        mineralLoadDTO.setCreatedAt(mineralLoad.getCreatedAt());

        if (mineralLoad.getBatch() != null) {
            mineralLoadDTO.setBatch(batchMapper.toDto(mineralLoad.getBatch()));
            mineralLoadDTO.setBatchId(mineralLoad.getBatch().getId());
        }

        if (mineralLoad.getDumpTruck() != null) {
            mineralLoadDTO.setDumpTruck(dumpTruckMapper.toDto(mineralLoad.getDumpTruck()));
            mineralLoadDTO.setDumpTruckId(mineralLoad.getDumpTruck().getId());
        }

        if (mineralLoad.getAgreedMineralLaws() != null) {
            mineralLoadDTO.setAgreedMineralLaws(
                    mineralLoad.getAgreedMineralLaws().stream().map(agreedMineralLawMapper::toDto).toList()
            );
        }


        if (mineralLoad.getProvider() != null) {
            mineralLoadDTO.setProvider(providerMapper.toDto(mineralLoad.getProvider()));
            mineralLoadDTO.setProviderId(mineralLoad.getProvider().getId());
        }

        if (mineralLoad.getDriver() != null) {
            mineralLoadDTO.setDriver(driverMapper.toDto(mineralLoad.getDriver()));
            mineralLoadDTO.setDriverId(mineralLoad.getDriver().getId());
        }

        if (mineralLoad.getCooperative() != null) {
            mineralLoadDTO.setCooperative(cooperativeMapper.toDto(mineralLoad.getCooperative()));
            mineralLoadDTO.setCooperativeId(mineralLoad.getCooperative().getId());
        }

        return mineralLoadDTO;
    }

    public MineralLoad toEntity(MineralLoadDTO mineralLoadDTO) {
        MineralLoad mineralLoad = new MineralLoad();
        mineralLoad.setId(mineralLoadDTO.getId());
        mineralLoad.setTicketId(mineralLoadDTO.getTicketId());
        mineralLoad.setBatchDate(mineralLoadDTO.getBatchDate());
        mineralLoad.setGrossWeight(mineralLoadDTO.getGrossWeight());
        mineralLoad.setNetWeight(mineralLoadDTO.getNetWeight());
        mineralLoad.setDumpTruckWeight(mineralLoadDTO.getDumpTruckWeight());
        mineralLoad.setCreatedAt(mineralLoadDTO.getCreatedAt());
        mineralLoad.setInternalBatchId(mineralLoadDTO.getInternalBatchId());

        return mineralLoad;
    }

    public void updateEntity(MineralLoad mineralLoad, MineralLoadDTO mineralLoadDTO) {
        Optional.ofNullable(mineralLoadDTO.getTicketId()).ifPresent(mineralLoad::setTicketId);
        Optional.ofNullable(mineralLoadDTO.getBatchDate()).ifPresent(mineralLoad::setBatchDate);
        Optional.ofNullable(mineralLoadDTO.getGrossWeight()).ifPresent(mineralLoad::setGrossWeight);
        Optional.ofNullable(mineralLoadDTO.getNetWeight()).ifPresent(mineralLoad::setNetWeight);
        Optional.ofNullable(mineralLoadDTO.getDumpTruckWeight()).ifPresent(mineralLoad::setDumpTruckWeight);
        Optional.ofNullable(mineralLoadDTO.getCreatedAt()).ifPresent(mineralLoad::setCreatedAt);
        Optional.ofNullable(mineralLoadDTO.getInternalBatchId()).ifPresent(mineralLoad::setInternalBatchId);
    }



}