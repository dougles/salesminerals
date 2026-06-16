package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.dto.ProviderDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@ActiveProfiles("test")
@Transactional
class ProviderServiceIntegrationTest {

    @Autowired
    private ProviderService providerService;

    private ProviderDTO savedProvider;

    @BeforeEach
    void setUp() {
        ProviderDTO dto = new ProviderDTO();
        dto.setContactName("John Doe");
        dto.setEmail("john@example.com");
        dto.setPhoneNumber("555-1234");
        dto.setCi("12345678");
        dto.setStatus((byte) 1);
        savedProvider = providerService.createProvider(dto);
    }

    @Test
    void createProvider_persistsToDatabase() {
        assertThat(savedProvider.getId()).isNotNull();
        assertThat(savedProvider.getContactName()).isEqualTo("John Doe");
        assertThat(savedProvider.getEmail()).isEqualTo("john@example.com");
        assertThat(savedProvider.getCi()).isEqualTo("12345678");
    }

    @Test
    void getProviderById_returnsPersistedProvider() {
        ProviderDTO found = providerService.getProviderById(savedProvider.getId());

        assertThat(found.getId()).isEqualTo(savedProvider.getId());
        assertThat(found.getContactName()).isEqualTo("John Doe");
        assertThat(found.getEmail()).isEqualTo("john@example.com");
    }

    @Test
    void getProviderById_notFound_throwsResourceNotFoundException() {
        assertThatThrownBy(() -> providerService.getProviderById(-1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("-1");
    }

    @Test
    void getAllProviders_containsSavedProvider() {
        Page<ProviderDTO> page = providerService.getAllProviders(PageRequest.of(0, 100));

        assertThat(page.getContent())
                .anyMatch(p -> p.getId().equals(savedProvider.getId()));
    }

    @Test
    void searchProviders_byName_returnsMatch() {
        Page<ProviderDTO> result = providerService.searchProviders("John Doe", PageRequest.of(0, 10));

        assertThat(result.getContent())
                .anyMatch(p -> p.getId().equals(savedProvider.getId()));
    }

    @Test
    void searchProviders_noMatch_returnsEmptyPage() {
        Page<ProviderDTO> result = providerService.searchProviders("__nobody__", PageRequest.of(0, 10));

        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void updateProvider_persistsChanges() {
        ProviderDTO update = new ProviderDTO();
        update.setId(savedProvider.getId());
        update.setContactName("Jane Doe");
        update.setEmail("jane@example.com");
        update.setPhoneNumber("555-9999");
        update.setCi("99999999");
        update.setStatus((byte) 0);

        providerService.updateProvider(savedProvider.getId(), update);

        ProviderDTO fromDb = providerService.getProviderById(savedProvider.getId());
        assertThat(fromDb.getContactName()).isEqualTo("Jane Doe");
        assertThat(fromDb.getEmail()).isEqualTo("jane@example.com");
    }

    @Test
    void deleteProvider_removesFromDatabase() {
        providerService.deleteProvider(savedProvider.getId());

        assertThatThrownBy(() -> providerService.getProviderById(savedProvider.getId()))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
