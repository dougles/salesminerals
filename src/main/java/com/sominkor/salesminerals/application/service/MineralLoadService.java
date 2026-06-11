package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.MineralLoadMapper;
import com.sominkor.salesminerals.domain.model.*;
import com.sominkor.salesminerals.domain.repository.*;
import com.sominkor.salesminerals.dto.MineralLoadDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.sominkor.salesminerals.util.CodeUtil.generateCode;
import static com.sominkor.salesminerals.util.CodeUtil.isGeneratedCode;

@Service
public class MineralLoadService {

    private final MineralLoadRepository mineralLoadRepository;

    private final BatchRepository batchRepository;

    private final DumpTruckRepository dumpTruckRepository;

    private  final DriverRepository driverRepository;

    private final ProviderRepository providerRepository;

    private final MineralLoadMapper mineralLoadMapper;

    private final CooperativeRepository cooperativeRepository;

    public MineralLoadService(MineralLoadRepository mineralLoadRepository,
                              BatchRepository batchRepository,
                              DumpTruckRepository dumpTruckRepository,
                              MineralLoadMapper mineralLoadMapper,
                              DriverRepository driverRepository,
                              ProviderRepository providerRepository,
                              CooperativeRepository cooperativeRepository) {
        this.mineralLoadRepository = mineralLoadRepository;
        this.mineralLoadMapper = mineralLoadMapper;
        this.batchRepository = batchRepository;
        this.dumpTruckRepository = dumpTruckRepository;
        this.driverRepository = driverRepository;
        this.providerRepository = providerRepository;
        this.cooperativeRepository = cooperativeRepository;
    }

    public Page<MineralLoadDTO> getAllMineralLoads(Pageable pageable) {

        return  mineralLoadRepository.findAll(pageable).map(mineralLoadMapper::toDto);
    }



    public Page<MineralLoadDTO> searchMineralLoads(String internalBatchId, Pageable pageable) {
        return  mineralLoadRepository.findByInternalBatchIdContainingIgnoreCase(internalBatchId, pageable)
                .map(mineralLoadMapper::toDto);
    }

    public MineralLoadDTO getMineralLoadById(long mineralLoadId) {
        MineralLoad mineralLoad = mineralLoadRepository.findById(mineralLoadId)
                .orElseThrow(() -> new ResourceNotFoundException("Mineral load not found with id: " + mineralLoadId));
        return mineralLoadMapper.toDto(mineralLoad);
    }

    @Transactional
    public MineralLoadDTO createMineralLoad(MineralLoadDTO mineralLoadDTO) {

        MineralLoad mineralLoad = mineralLoadMapper.toEntity(mineralLoadDTO);

        Batch batch = batchRepository.findById(mineralLoadDTO.getBatchId())
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with id: " + mineralLoadDTO.getBatchId()));

        if (isGeneratedCode(batch.getCodeCounter(), mineralLoad.getInternalBatchId())) {
            String newCode = generateCode(batch.getCodeCounter());
            mineralLoad.setInternalBatchId(newCode);
            batch.setCodeCounter(newCode);
        }

        mineralLoad.setBatch(batch);

        DumpTruck truck = dumpTruckRepository.findById(mineralLoadDTO.getDumpTruckId())
                .orElseThrow(() -> new ResourceNotFoundException("Dump truck not found with id: " + mineralLoadDTO.getDumpTruckId()));
        mineralLoad.setDumpTruck(truck);

        Provider provider = providerRepository.findById(mineralLoadDTO.getProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with id: " + mineralLoadDTO.getProviderId()));
        mineralLoad.setProvider(provider);

        Driver driver = driverRepository.findById(mineralLoadDTO.getDriverId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id: " + mineralLoadDTO.getDriverId()));
        mineralLoad.setDriver(driver);

        Cooperative cooperative = cooperativeRepository.findById(mineralLoadDTO.getCooperativeId())
                .orElseThrow(() -> new ResourceNotFoundException("Cooperative not found with id: " + mineralLoadDTO.getCooperativeId()));
        mineralLoad.setCooperative(cooperative);


        mineralLoad = mineralLoadRepository.save(mineralLoad);

        return mineralLoadMapper.toDto(mineralLoad);
    }

    @Transactional
    public MineralLoadDTO updateMineralLoad(long mineralLoadId, MineralLoadDTO mineralLoadDTO) {

        MineralLoad mineralLoad = mineralLoadRepository.findById(mineralLoadId)
                .orElseThrow(() -> new ResourceNotFoundException("Mineral load not found with id: " + mineralLoadId));

        mineralLoadMapper.updateEntity(mineralLoad, mineralLoadDTO);

        Batch batch = batchRepository.findById(mineralLoadDTO.getBatchId())
                .orElseThrow(() -> new ResourceNotFoundException("Batch not found with id: " + mineralLoadDTO.getBatchId()));
        mineralLoad.setBatch(batch);

        DumpTruck truck = dumpTruckRepository.findById(mineralLoadDTO.getDumpTruckId())
                .orElseThrow(() -> new ResourceNotFoundException("Dump truck not found with id: " + mineralLoadDTO.getDumpTruckId()));
        mineralLoad.setDumpTruck(truck);

        Provider provider = providerRepository.findById(mineralLoadDTO.getProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with id: " + mineralLoadDTO.getProviderId()));
        mineralLoad.setProvider(provider);

        Driver driver = driverRepository.findById(mineralLoadDTO.getDriverId())
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id: " + mineralLoadDTO.getDriverId()));
        mineralLoad.setDriver(driver);

        Cooperative cooperative = cooperativeRepository.findById(mineralLoadDTO.getCooperativeId())
                .orElseThrow(() -> new ResourceNotFoundException("Cooperative not found with id: " + mineralLoadDTO.getCooperativeId()));
        mineralLoad.setCooperative(cooperative);


        MineralLoad updatedMineralLoad = mineralLoadRepository.save(mineralLoad);

        return mineralLoadMapper.toDto(updatedMineralLoad);
    }

    public void deleteMineralLoad(long mineralLoadId) {
        mineralLoadRepository.deleteById(mineralLoadId);
    }
}
