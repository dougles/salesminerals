package com.sominkor.salesminerals.application.service;

import com.sominkor.salesminerals.domain.model.*;
import com.sominkor.salesminerals.domain.repository.*;
import com.sominkor.salesminerals.dto.MineralLoadDTO;
import com.sominkor.salesminerals.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// Uses the real PostgreSQL datasource. Each test rolls back automatically.
// To switch to Testcontainers: add @Testcontainers, @Container PostgreSQLContainer,
// and @DynamicPropertySource — then the local DB is no longer needed in CI.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@ActiveProfiles("test")
@Transactional
class MineralLoadServiceIntegrationTest {

    @Autowired private MineralLoadService mineralLoadService;
    @Autowired private MineralRepository mineralRepository;
    @Autowired
    private SectionRepository sectionRepository;
    @Autowired
    private BatchRepository batchRepository;
    @Autowired
    private DumpTruckRepository dumpTruckRepository;
    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private ProviderRepository providerRepository;
    @Autowired
    private CooperativeRepository cooperativeRepository;

    
    private Long batchId, dumpTruckId, driverId, providerId, cooperativeId;

    @BeforeEach
    void setUp() {
        Mineral mineral = new Mineral();
        mineral.setName("Gold");
        mineral.setAbbreviation("Au");
        mineral.setStatus((byte) 1);
        mineral = mineralRepository.save(mineral);

        Section section = new Section();
        section.setName("Section A");
        section.setCode("S-001");
        section.setCodeCounter("S-001-0");
        section.setSection("A");
        section.setStatus((short) 1);
        section = sectionRepository.save(section);

        Batch batch = new Batch();
        batch.setMineral(mineral);
        batch.setSection(section);
        batch.setStockSectionCode("S-001");
        batch.setCodeCounter("B-001-0");
        batch.setStatus((byte) 1);
        batch = batchRepository.save(batch);
        batchId = batch.getId();

        DumpTruck truck = new DumpTruck();
        truck.setPlate("ABC-123");
        truck.setDriver("Test Driver");
        truck.setStatus((byte) 1);
        truck = dumpTruckRepository.save(truck);
        dumpTruckId = truck.getId();

        Driver driver = new Driver();
        driver.setDriverName("Test Driver");
        driver.setCi("99999999");
        driver = driverRepository.save(driver);
        driverId = driver.getId();

        Provider provider = new Provider();
        provider.setContactName("Test Provider");
        provider.setStatus((byte) 1);
        provider = providerRepository.save(provider);
        providerId = provider.getId();

        Cooperative cooperative = new Cooperative();
        cooperative.setName("Test Cooperative");
        cooperative.setNim("NIM-001");
        cooperative.setStatus((short) 1);
        cooperative = cooperativeRepository.save(cooperative);
        cooperativeId = cooperative.getId();
    }

    private MineralLoadDTO buildDto() {
        MineralLoadDTO dto = new MineralLoadDTO();
        dto.setBatchId(batchId);
        dto.setDumpTruckId(dumpTruckId);
        dto.setDriverId(driverId);
        dto.setProviderId(providerId);
        dto.setCooperativeId(cooperativeId);
        dto.setTicketId("T-001");
        dto.setBatchDate(LocalDate.of(2026, 6, 12));
        dto.setGrossWeight(BigDecimal.valueOf(100.500));
        dto.setNetWeight(BigDecimal.valueOf(90.000));
        dto.setDumpTruckWeight(BigDecimal.valueOf(10.500));
        // "B-001-1" shares prefix "B-001-" with codeCounter "B-001-0" → triggers auto-generation
        dto.setInternalBatchId("B-001-1");
        return dto;
        // 
    }

    @Test
    void createMineralLoad_persistsWithAllReferences() {
        MineralLoadDTO result = mineralLoadService.createMineralLoad(buildDto());

        assertThat(result.getId()).isNotNull();
        assertThat(result.getInternalBatchId()).isEqualTo("B-001-1");
        assertThat(result.getTicketId()).isEqualTo("T-001");
        assertThat(result.getProvider().getId()).isEqualTo(providerId);
        assertThat(result.getDriver().getId()).isEqualTo(driverId);
        assertThat(result.getBatch().getId()).isEqualTo(batchId);
    }

    @Test
    void createMineralLoad_missingBatch_throwsResourceNotFoundException() {
        MineralLoadDTO dto = buildDto();
        dto.setBatchId(-1L);

        assertThatThrownBy(() -> mineralLoadService.createMineralLoad(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("-1");
    }

    @Test
    void createMineralLoad_missingDumpTruck_throwsResourceNotFoundException() {
        MineralLoadDTO dto = buildDto();
        dto.setDumpTruckId(-1L);

        assertThatThrownBy(() -> mineralLoadService.createMineralLoad(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("-1");
    }

    @Test
    void createMineralLoad_missingProvider_throwsResourceNotFoundException() {
        MineralLoadDTO dto = buildDto();
        dto.setProviderId(-1L);

        assertThatThrownBy(() -> mineralLoadService.createMineralLoad(dto))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("-1");
    }

    @Test
    void getMineralLoadById_found_returnsDto() {
        MineralLoadDTO created = mineralLoadService.createMineralLoad(buildDto());

        MineralLoadDTO found = mineralLoadService.getMineralLoadById(created.getId());

        assertThat(found.getId()).isEqualTo(created.getId());
        assertThat(found.getTicketId()).isEqualTo("T-001");
    }

    @Test
    void getMineralLoadById_notFound_throwsResourceNotFoundException() {
        assertThatThrownBy(() -> mineralLoadService.getMineralLoadById(-1L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("-1");
    }

    @Test
    void updateMineralLoad_persistsChanges() {
        MineralLoadDTO created = mineralLoadService.createMineralLoad(buildDto());

        MineralLoadDTO updateDto = buildDto();
        updateDto.setTicketId("T-UPDATED");
        updateDto.setGrossWeight(BigDecimal.valueOf(200.000));

        mineralLoadService.updateMineralLoad(created.getId(), updateDto);

        MineralLoadDTO fromDb = mineralLoadService.getMineralLoadById(created.getId());
        assertThat(fromDb.getTicketId()).isEqualTo("T-UPDATED");
        assertThat(fromDb.getGrossWeight()).isEqualByComparingTo(BigDecimal.valueOf(200.000));
    }

    @Test
    void deleteMineralLoad_removesFromDatabase() {
        MineralLoadDTO created = mineralLoadService.createMineralLoad(buildDto());

        mineralLoadService.deleteMineralLoad(created.getId());

        assertThatThrownBy(() -> mineralLoadService.getMineralLoadById(created.getId()))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
