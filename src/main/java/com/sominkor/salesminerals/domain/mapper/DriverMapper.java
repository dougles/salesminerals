package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Driver;
import com.sominkor.salesminerals.dto.DriverDTO;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

    public DriverDTO toDto(Driver driver) {
        DriverDTO driverDTO = new DriverDTO();
        driverDTO.setId(driver.getId());
        driverDTO.setDriverName(driver.getDriverName());
        driverDTO.setCi(driver.getCi());
        driverDTO.setCreatedAt(driver.getCreatedAt());
        driverDTO.setUpdatedAt(driver.getUpdatedAt());


        return driverDTO;
    }

    public Driver toEntity(DriverDTO driverDTO) {
        Driver driver = new Driver();

        driver.setId(driverDTO.getId());
        driver.setDriverName(driverDTO.getDriverName());
        driver.setCi(driverDTO.getCi());
        driver.setCreatedAt(driverDTO.getCreatedAt());
        driver.setUpdatedAt(driverDTO.getUpdatedAt());

        return driver;
    }
}