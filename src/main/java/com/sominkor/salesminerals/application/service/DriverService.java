package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.DriverMapper;
import com.sominkor.salesminerals.domain.model.Driver;
import com.sominkor.salesminerals.domain.repository.DriverRepository;
import com.sominkor.salesminerals.dto.DriverDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DriverService {

    private final DriverRepository driverRepository;
    private final DriverMapper driverMapper;

    public DriverService(DriverRepository driverRepository, DriverMapper driverMapper) {
        this.driverRepository = driverRepository;
        this.driverMapper = driverMapper;
    }

    @Transactional(readOnly = true)
    public Page<DriverDTO> getAllDrivers(Pageable pageable) {
        return driverRepository.findAll(pageable).map(driverMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<DriverDTO> searchDrivers(String name, Pageable pageable) {
        return driverRepository.findByDriverNameContainingIgnoreCase(name, pageable)
                .map(driverMapper::toDto);
    }

    @Transactional(readOnly = true)
    public DriverDTO getDriverById(long driverId) {
        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new ResourceNotFoundException("Driver not found with id: " + driverId));
        return driverMapper.toDto(driver);
    }

    public DriverDTO createDriver(DriverDTO driverDTO) {
        Driver driver = driverMapper.toEntity(driverDTO);
        driver = driverRepository.save(driver);

        return driverMapper.toDto(driver);
    }

    public DriverDTO updateDriver(long driverId, DriverDTO driverDTO) {

        Driver driver = driverMapper.toEntity(driverDTO);

        Driver updatedDriver = driverRepository.save(driver);

        return driverMapper.toDto(updatedDriver);
    }

    public void deleteDriver(long driverId) {
         driverRepository.deleteById(driverId);
    }

}
