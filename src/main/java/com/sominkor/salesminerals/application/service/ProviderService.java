package com.sominkor.salesminerals.application.service;



import com.sominkor.salesminerals.domain.mapper.ProviderMapper;
import com.sominkor.salesminerals.domain.model.Provider;
import com.sominkor.salesminerals.domain.repository.ProviderRepository;
import com.sominkor.salesminerals.dto.ProviderDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProviderService {

    private final ProviderRepository providerRepository;
    private final ProviderMapper providerMapper;


    public ProviderService(ProviderRepository providerRepository, ProviderMapper providerMapper ) {
        this.providerMapper = providerMapper;
        this.providerRepository = providerRepository;
    }


    @Transactional(readOnly = true)
    public Page<ProviderDTO> getAllProviders(Pageable pageable) {
        return providerRepository.findAll(pageable).map(providerMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ProviderDTO> searchProviders(String name, Pageable pageable) {
        return providerRepository.findByContactNameIgnoreCase(name, pageable)
                .map(providerMapper::toDto);
    }

    @Transactional(readOnly = true)
    public ProviderDTO getProviderById(long providerId) {
        Provider provider = providerRepository.findById(providerId)
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with id: " + providerId));
        return providerMapper.toDto(provider);
    }

    public ProviderDTO createProvider(ProviderDTO providerDTO) {
        Provider provider = providerMapper.toEntity(providerDTO);

        provider = providerRepository.save(provider);

        return providerMapper.toDto(provider);
    }

    public ProviderDTO updateProvider(long mineralId, ProviderDTO providerDTO) {

        Provider provider = providerMapper.toEntity(providerDTO);

        Provider updatedProvider = providerRepository.save(provider);

        return providerMapper.toDto(updatedProvider);
    }

    public void deleteProvider(Long providerId) {
        providerRepository.deleteById(providerId);
    }

}
