package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.DumpTruck;
import com.sominkor.salesminerals.dto.DumpTruckDTO;
import org.springframework.stereotype.Component;

@Component
public class DumpTruckMapper {
    public DumpTruckDTO toDto(DumpTruck dumpTruck) {
        DumpTruckDTO dumpTruckDTO = new DumpTruckDTO();


        dumpTruckDTO.setId(dumpTruck.getId());
        dumpTruckDTO.setPlate(dumpTruck.getPlate());
        dumpTruckDTO.setModel(dumpTruck.getModel());
        dumpTruckDTO.setDriver(dumpTruck.getDriver());
        dumpTruckDTO.setModel(dumpTruck.getModel());
        dumpTruckDTO.setPhoneNumber(dumpTruck.getPhoneNumber());



        return dumpTruckDTO;
    }

    public DumpTruck toEntity(DumpTruckDTO dumpTruckDTO) {
        DumpTruck dumpTruck = new DumpTruck();

        dumpTruck.setId(dumpTruckDTO.getId());
        dumpTruck.setPlate(dumpTruckDTO.getPlate());
        dumpTruck.setModel(dumpTruckDTO.getModel());
        dumpTruck.setDriver(dumpTruckDTO.getDriver());
        dumpTruck.setModel(dumpTruckDTO.getModel());
        dumpTruck.setPhoneNumber(dumpTruckDTO.getPhoneNumber());

        return dumpTruck;
    }

}