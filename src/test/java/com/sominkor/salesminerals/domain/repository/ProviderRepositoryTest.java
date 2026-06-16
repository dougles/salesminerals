package com.sominkor.salesminerals.domain.repository;

import com.sominkor.salesminerals.domain.model.Provider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

// Uses the real PostgreSQL datasource. Each test rolls back automatically.
// To switch to Testcontainers: add @Testcontainers, @Container PostgreSQLContainer,
// and @DynamicPropertySource — then remove @AutoConfigureTestDatabase.
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
@Transactional
class ProviderRepositoryTest {

    @Autowired
    private ProviderRepository providerRepository;

    @BeforeEach
    void setUp() {
        Provider p1 = new Provider();
        p1.setContactName("John Doe");
        p1.setEmail("john@example.com");
        p1.setStatus((byte) 1);
        providerRepository.save(p1);

        Provider p2 = new Provider();
        p2.setContactName("Jane Smith");
        p2.setEmail("jane@example.com");
        p2.setStatus((byte) 1);
        providerRepository.save(p2);
    }

    @Test
    void findByContactNameIgnoreCase_exactMatch_returnsProvider() {
        Page<Provider> result = providerRepository.findByContactNameIgnoreCase("John Doe", PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getContactName()).isEqualTo("John Doe");
    }

    @Test
    void findByContactNameIgnoreCase_upperCase_returnsProvider() {
        Page<Provider> result = providerRepository.findByContactNameIgnoreCase("JOHN DOE", PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getEmail()).isEqualTo("john@example.com");
    }

    @Test
    void findByContactNameIgnoreCase_lowerCase_returnsProvider() {
        Page<Provider> result = providerRepository.findByContactNameIgnoreCase("jane smith", PageRequest.of(0, 10));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getContactName()).isEqualTo("Jane Smith");
    }

    @Test
    void findByContactNameIgnoreCase_noMatch_returnsEmptyPage() {
        Page<Provider> result = providerRepository.findByContactNameIgnoreCase("Nobody", PageRequest.of(0, 10));

        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void findByContactNameIgnoreCase_partialName_returnsEmptyPage() {
        // findByContactNameIgnoreCase is exact-match (not LIKE), so partial name returns nothing
        Page<Provider> result = providerRepository.findByContactNameIgnoreCase("John", PageRequest.of(0, 10));

        assertThat(result.getContent()).isEmpty();
    }

    @Test
    void findByContactNameIgnoreCase_pagination_firstPageSizeOne_returnsOneResult() {
        Provider p3 = new Provider();
        p3.setContactName("John Doe");
        p3.setStatus((byte) 1);
        providerRepository.save(p3);

        Page<Provider> result = providerRepository.findByContactNameIgnoreCase("John Doe", PageRequest.of(0, 1));

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getTotalElements()).isEqualTo(2);
    }
}
