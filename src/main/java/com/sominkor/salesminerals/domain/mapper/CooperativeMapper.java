package com.sominkor.salesminerals.domain.mapper;

import com.sominkor.salesminerals.domain.model.Cooperative;
import com.sominkor.salesminerals.dto.CooperativeDTO;
import org.springframework.stereotype.Component;

@Component
public class CooperativeMapper {

    public CooperativeDTO toDto(Cooperative cooperative) {
        CooperativeDTO cooperativeDTO = new CooperativeDTO();
        cooperativeDTO.setId(cooperative.getId());
        cooperativeDTO.setName(cooperative.getName());
        cooperativeDTO.setNim(cooperative.getNim());
        cooperativeDTO.setArea(cooperative.getArea());
        cooperativeDTO.setTown(cooperative.getTown());
        cooperativeDTO.setTownCode(cooperative.getTownCode());
        cooperativeDTO.setLocation(cooperative.getLocation());
        cooperativeDTO.setRegionalFederation(cooperative.getRegionalFederation());
        cooperativeDTO.setInsurance(cooperative.getInsurance());
        cooperativeDTO.setNit(cooperative.getNit());
        cooperativeDTO.setStatus(cooperative.getStatus());

        return cooperativeDTO;
    }

    public Cooperative toEntity(CooperativeDTO cooperativeDTO) {
        Cooperative cooperative = new Cooperative();
        cooperative.setId(cooperativeDTO.getId());
        cooperative.setName(cooperativeDTO.getName());
        cooperative.setNim(cooperativeDTO.getNim());
        cooperative.setArea(cooperativeDTO.getArea());
        cooperative.setTown(cooperativeDTO.getTown());
        cooperative.setTownCode(cooperativeDTO.getTownCode());
        cooperative.setLocation(cooperativeDTO.getLocation());
        cooperative.setRegionalFederation(cooperativeDTO.getRegionalFederation());
        cooperative.setInsurance(cooperativeDTO.getInsurance());
        cooperative.setNit(cooperativeDTO.getNit());
        cooperative.setStatus(cooperativeDTO.getStatus());

        return cooperative;
    }
}