package com.sominkor.salesminerals.domain.mapper;


import com.sominkor.salesminerals.domain.model.Provider;
import com.sominkor.salesminerals.dto.ProviderDTO;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapper {

    public ProviderDTO toDto(Provider provider) {
        ProviderDTO providerDTO = new ProviderDTO();

        providerDTO.setId(provider.getId());
        providerDTO.setCi(provider.getCi());
        providerDTO.setEmail(provider.getEmail());
        providerDTO.setPhoneNumber(provider.getPhoneNumber());
        providerDTO.setStatus(provider.getStatus());
        providerDTO.setContactName(provider.getContactName());
        providerDTO.setUpdatedAt(provider.getUpdatedAt());
        providerDTO.setCreatedAt(provider.getCreatedAt());


        return providerDTO;
    }

    public Provider toEntity(ProviderDTO providerDTO) {
        Provider provider = new Provider();
        provider.setId(providerDTO.getId());

        provider.setCi(providerDTO.getCi());

        provider.setEmail(providerDTO.getEmail());
        provider.setPhoneNumber(providerDTO.getPhoneNumber());
        provider.setStatus(providerDTO.getStatus());
        provider.setContactName(providerDTO.getContactName());
        provider.setUpdatedAt(providerDTO.getUpdatedAt());
        provider.setCreatedAt(providerDTO.getCreatedAt());

        return provider;
    }
}