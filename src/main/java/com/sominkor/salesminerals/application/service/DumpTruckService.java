package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.DumpTruckMapper;
import com.sominkor.salesminerals.domain.model.DumpTruck;
import com.sominkor.salesminerals.domain.repository.DumpTruckRepository;
import com.sominkor.salesminerals.dto.DumpTruckDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DumpTruckService {


    private final DumpTruckRepository dumpTruckRepository;
    private final DumpTruckMapper dumpTruckMapper;

    public DumpTruckService(DumpTruckRepository dumpTruckRepository, DumpTruckMapper dumpTruckMapper) {
        this.dumpTruckRepository = dumpTruckRepository;
        this.dumpTruckMapper = dumpTruckMapper;
    }

    @Transactional(readOnly = true)
    public Page<DumpTruckDTO> getAllDumpTrucks(Pageable pageable) {
        return dumpTruckRepository.findAll(pageable).map(dumpTruckMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<DumpTruckDTO> searchDumpTrucks(String plate, Pageable pageable) {
        return dumpTruckRepository.findByPlateContainingIgnoreCase(plate, pageable)
                .map(dumpTruckMapper::toDto);
    }

    @Transactional(readOnly = true)
    public DumpTruckDTO getDumpTruckById(long dumpTruckId) {
        DumpTruck dumpTruck = dumpTruckRepository.findById(dumpTruckId)
                .orElseThrow(() -> new ResourceNotFoundException("Dump truck not found with id: " + dumpTruckId));
        return dumpTruckMapper.toDto(dumpTruck);
    }

    public DumpTruckDTO createDumpTruck(DumpTruckDTO dumpTruckDTO) {
        DumpTruck dumpTruck = dumpTruckMapper.toEntity(dumpTruckDTO);
        dumpTruck = dumpTruckRepository.save(dumpTruck);

        return dumpTruckMapper.toDto(dumpTruck);
    }

    public DumpTruckDTO updateDumpTruck(long dumpTruckId, DumpTruckDTO dumpTruckDTO) {

        DumpTruck dumpTruck = dumpTruckMapper.toEntity(dumpTruckDTO);

        DumpTruck updatedDumpTruck = dumpTruckRepository.save(dumpTruck);

        return dumpTruckMapper.toDto(updatedDumpTruck);
    }

    public void deleteDumpTruck(long dumpTruckId) {
        dumpTruckRepository.deleteById(dumpTruckId);
    }


}
