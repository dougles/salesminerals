package com.sominkor.salesminerals.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class MineralLoadDTO {

    private Long id;

    private Long dumpTruckId;

    private Long batchId;

    private Long providerId;

    private Long driverId;

    private Long cooperativeId;

    private String internalBatchId;

    private BatchDTO batch;

    private DumpTruckDTO dumpTruck;

    private DriverDTO driver;

    private ProviderDTO provider;

    private CooperativeDTO cooperative;

    private List<AgreedMineralLawDTO> agreedMineralLaws;

    private String loadTruckId;

    private String ticketId;

    private LocalDate batchDate;

    private BigDecimal grossWeight;

    private BigDecimal netWeight;

    private BigDecimal dumpTruckWeight;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public MineralLoadDTO(){

    }

    public MineralLoadDTO(Long id, String loadTruckId, String ticketId, LocalDate batchDate, BigDecimal grossWeight, BigDecimal netWeight, BigDecimal dumpTruckWeight, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.loadTruckId = loadTruckId;
        this.ticketId = ticketId;
        this.batchDate = batchDate;
        this.grossWeight = grossWeight;
        this.netWeight = netWeight;
        this.dumpTruckWeight = dumpTruckWeight;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    protected void onCreate() {
        this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getDumpTruckId() {
        return dumpTruckId;
    }

    public void setDumpTruckId(Long dumpTruckId) {
        this.dumpTruckId = dumpTruckId;
    }

    public String getInternalBatchId() {
        return internalBatchId;
    }

    public void setInternalBatchId(String internalBatchId) {
        this.internalBatchId = internalBatchId;
    }

    public Long getCooperativeId() {
        return cooperativeId;
    }

    public void setCooperativeId(Long cooperativeId) {
        this.cooperativeId = cooperativeId;
    }

    public CooperativeDTO getCooperative() {
        return cooperative;
    }

    public void setCooperative(CooperativeDTO cooperative) {
        this.cooperative = cooperative;
    }

    public Long getProviderId() {
        return providerId;
    }

    public void setProviderId(Long providerId) {
        this.providerId = providerId;
    }

    public DriverDTO getDriver() {
        return driver;
    }

    public void setDriver(DriverDTO driver) {
        this.driver = driver;
    }

    public ProviderDTO getProvider() {
        return provider;
    }

    public void setProvider(ProviderDTO provider) {
        this.provider = provider;
    }

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

    public BatchDTO getBatch() {
        return batch;
    }

    public void setBatch(BatchDTO batch) {
        this.batch = batch;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public DumpTruckDTO getDumpTruck() {
        return dumpTruck;
    }

    public void setDumpTruck(DumpTruckDTO dumpTruck) {
        this.dumpTruck = dumpTruck;
    }

    public List<AgreedMineralLawDTO> getAgreedMineralLaws() {
        return agreedMineralLaws;
    }

    public void setAgreedMineralLaws(List<AgreedMineralLawDTO> agreedMineralLaws) {
        this.agreedMineralLaws = agreedMineralLaws;
    }

    public String getLoadTruckId() {
        return loadTruckId;
    }

    public void setLoadTruckId(String loadTruckId) {
        this.loadTruckId = loadTruckId;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public LocalDate getBatchDate() {
        return batchDate;
    }

    public void setBatchDate(LocalDate batchDate) {
        this.batchDate = batchDate;
    }

    public BigDecimal getGrossWeight() {
        return grossWeight;
    }

    public void setGrossWeight(BigDecimal grossWeight) {
        this.grossWeight = grossWeight;
    }

    public BigDecimal getNetWeight() {
        return netWeight;
    }

    public void setNetWeight(BigDecimal netWeight) {
        this.netWeight = netWeight;
    }

    public BigDecimal getDumpTruckWeight() {
        return dumpTruckWeight;
    }

    public void setDumpTruckWeight(BigDecimal dumpTruckWeight) {
        this.dumpTruckWeight = dumpTruckWeight;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}