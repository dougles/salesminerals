package com.sominkor.salesminerals.api.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sominkor.salesminerals.domain.model.Provider;
import com.sominkor.salesminerals.domain.repository.ProviderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// Uses the real PostgreSQL datasource. Each test rolls back automatically.
// JWT filter passes through when no Authorization header is present,
// so @WithMockUser sets the security context that Spring Security uses.
// To switch to Testcontainers: add @Testcontainers, @Container PostgreSQLContainer,
// and @DynamicPropertySource.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
@WithMockUser
class ProviderControllerIntegrationTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private ProviderRepository providerRepository;

    private Long savedProviderId;

    @BeforeEach
    void setUp() {
        Provider p = new Provider();
        p.setContactName("John Doe");
        p.setEmail("john@example.com");
        p.setPhoneNumber("555-1234");
        p.setCi("12345678");
        p.setStatus((byte) 1);
        savedProviderId = providerRepository.save(p).getId();
    }

    @Test
    void createProvider_returns201WithBody() throws Exception {
        String body = """
                {
                  "contactName": "Alice",
                  "email": "alice@example.com",
                  "phoneNumber": "555-9999",
                  "ci": "11111111",
                  "status": 1
                }
                """;

        mockMvc.perform(post("/api/providers")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.contactName").value("Alice"))
                .andExpect(jsonPath("$.email").value("alice@example.com"));
    }

    @Test
    void getProviderById_existingId_returns200() throws Exception {
        mockMvc.perform(get("/api/providers/{id}", savedProviderId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(savedProviderId))
                .andExpect(jsonPath("$.contactName").value("John Doe"))
                .andExpect(jsonPath("$.email").value("john@example.com"));
    }

    @Test
    void getProviderById_notFound_returns404() throws Exception {
        mockMvc.perform(get("/api/providers/{id}", -1L))
                .andExpect(status().isNotFound());
    }

    @Test
    void getAllProviders_returnsPaginatedResponse() throws Exception {
        mockMvc.perform(get("/api/providers")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[*].id", hasItem(savedProviderId.intValue())));
    }

    @Test
    void updateProvider_returns200WithUpdatedData() throws Exception {
        String body = """
                {
                  "id": %d,
                  "contactName": "Jane Doe",
                  "email": "jane@example.com",
                  "phoneNumber": "555-0000",
                  "ci": "12345678",
                  "status": 1
                }
                """.formatted(savedProviderId);

        mockMvc.perform(put("/api/providers/{id}", savedProviderId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contactName").value("Jane Doe"))
                .andExpect(jsonPath("$.email").value("jane@example.com"));
    }

    @Test
    void deleteProvider_returns204() throws Exception {
        mockMvc.perform(delete("/api/providers/{id}", savedProviderId))
                .andExpect(status().isNoContent());
    }

    @Test
    void searchProviders_byName_returnsMatch() throws Exception {
        mockMvc.perform(get("/api/providers/search")
                        .param("name", "John Doe")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.content[*].contactName", hasItem("John Doe")));
    }

    @Test
    void searchProviders_noMatch_returnsEmptyPage() throws Exception {
        mockMvc.perform(get("/api/providers/search")
                        .param("name", "__nobody__")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isEmpty());
    }
}
