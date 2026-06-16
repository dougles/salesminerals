package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.mapper.ProviderMapper;
import com.sominkor.salesminerals.domain.model.Provider;
import com.sominkor.salesminerals.domain.repository.ProviderRepository;
import com.sominkor.salesminerals.dto.ProviderDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProviderServiceTest {

    @Mock
    private ProviderRepository providerRepository;

    @Mock
    private ProviderMapper providerMapper;

    @InjectMocks
    private ProviderService providerService;

    private Provider provider;
    private ProviderDTO providerDTO;

    @BeforeEach
    void setUp() {
        LocalDateTime now = LocalDateTime.of(2026, 6, 12, 10, 0);

        provider = new Provider();
        provider.setId(1L);
        provider.setContactName("John Doe");
        provider.setEmail("john@example.com");
        provider.setPhoneNumber("555-1234");
        provider.setCi("12345678");
        provider.setStatus((byte) 1);
        provider.setCreatedAt(now);
        provider.setUpdatedAt(now);

        providerDTO = new ProviderDTO(1L, "12345678", "John Doe", "john@example.com",
                "555-1234", (byte) 1, now, now);
    }

    @Test
    void getAllProviders_returnsPageOfDtos() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Provider> providerPage = new PageImpl<>(List.of(provider));

        when(providerRepository.findAll(pageable)).thenReturn(providerPage);
        when(providerMapper.toDto(provider)).thenReturn(providerDTO);

        Page<ProviderDTO> result = providerService.getAllProviders(pageable);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getContactName()).isEqualTo("John Doe");
        verify(providerRepository).findAll(pageable);
    }

    @Test
    void getAllProviders_emptyPage_returnsEmptyPage() {
        Pageable pageable = PageRequest.of(0, 10);
        when(providerRepository.findAll(pageable)).thenReturn(Page.empty());

        Page<ProviderDTO> result = providerService.getAllProviders(pageable);

        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void searchProviders_returnsMatchingDtos() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<Provider> providerPage = new PageImpl<>(List.of(provider));

        when(providerRepository.findByContactNameIgnoreCase("John Doe", pageable)).thenReturn(providerPage);
        when(providerMapper.toDto(provider)).thenReturn(providerDTO);

        Page<ProviderDTO> result = providerService.searchProviders("John Doe", pageable);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getContactName()).isEqualTo("John Doe");
    }

    @Test
    void searchProviders_noMatch_returnsEmptyPage() {
        Pageable pageable = PageRequest.of(0, 10);
        when(providerRepository.findByContactNameIgnoreCase("Unknown", pageable)).thenReturn(Page.empty());

        Page<ProviderDTO> result = providerService.searchProviders("Unknown", pageable);

        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void getProviderById_existingId_returnsDto() {
        when(providerRepository.findById(1L)).thenReturn(Optional.of(provider));
        when(providerMapper.toDto(provider)).thenReturn(providerDTO);

        ProviderDTO result = providerService.getProviderById(1L);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getContactName()).isEqualTo("John Doe");
        assertThat(result.getEmail()).isEqualTo("john@example.com");
    }

    @Test
    void getProviderById_notFound_throwsResourceNotFoundException() {
        when(providerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> providerService.getProviderById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void createProvider_savesAndReturnsDto() {
        when(providerMapper.toEntity(providerDTO)).thenReturn(provider);
        when(providerRepository.save(provider)).thenReturn(provider);
        when(providerMapper.toDto(provider)).thenReturn(providerDTO);

        ProviderDTO result = providerService.createProvider(providerDTO);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getCi()).isEqualTo("12345678");
        verify(providerRepository).save(provider);
    }

    @Test
    void updateProvider_savesAndReturnsUpdatedDto() {
        ProviderDTO updatedDTO = new ProviderDTO(1L, "12345678", "Jane Doe", "jane@example.com",
                "555-5678", (byte) 1, providerDTO.getCreatedAt(), providerDTO.getUpdatedAt());
        Provider updatedEntity = new Provider();
        updatedEntity.setId(1L);
        updatedEntity.setContactName("Jane Doe");

        when(providerMapper.toEntity(updatedDTO)).thenReturn(updatedEntity);
        when(providerRepository.save(updatedEntity)).thenReturn(updatedEntity);
        when(providerMapper.toDto(updatedEntity)).thenReturn(updatedDTO);

        ProviderDTO result = providerService.updateProvider(1L, updatedDTO);

        assertThat(result.getContactName()).isEqualTo("Jane Doe");
        verify(providerRepository).save(updatedEntity);
    }

    @Test
    void deleteProvider_callsRepositoryDeleteById() {
        doNothing().when(providerRepository).deleteById(1L);

        providerService.deleteProvider(1L);

        verify(providerRepository).deleteById(1L);
    }
}
