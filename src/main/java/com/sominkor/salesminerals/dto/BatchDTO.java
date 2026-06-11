package com.sominkor.salesminerals.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;


public class BatchDTO {

    private Long id;

    private SectionDTO section;

    private MineralDTO mineral;

    private Long stockId;

    private Long mineralId;

    private Long sectionId;

    private String stockSectionCode;

    private Byte status = 0; // def

    private String codeCounter;

    private LocalDate creationDate;

    private LocalDate startProcess;

    private LocalDate endProcess;

    private LocalDate starDrying;

    private LocalDate endDrying;

    private BigDecimal finalWeight;

    private BigDecimal finalLaw;

    private String internalBatchId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public BatchDTO(){

    }

    public BatchDTO(Long id, String internalBatchId, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.internalBatchId = internalBatchId;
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

    public Long getSectionId() {
        return sectionId;
    }

    public void setSectionId(Long sectionId) {
        this.sectionId = sectionId;
    }

    public SectionDTO getSection() {
        return section;
    }

    public void setSection(SectionDTO section) {
        this.section = section;
    }


    public MineralDTO getMineral() {
        return mineral;
    }

    public Long getMineralId() {
        return mineralId;
    }

    public void setMineralId(Long mineralId) {
        this.mineralId = mineralId;
    }

    public void setMineral(MineralDTO mineral) {
        this.mineral = mineral;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public LocalDate getStartProcess() {
        return startProcess;
    }

    public String getCodeCounter() {
        return codeCounter;
    }

    public void setCodeCounter(String codeCounter) {
        this.codeCounter = codeCounter;
    }

    public void setStartProcess(LocalDate startProcess) {
        this.startProcess = startProcess;
    }

    public LocalDate getEndProcess() {
        return endProcess;
    }

    public void setEndProcess(LocalDate endProcess) {
        this.endProcess = endProcess;
    }

    public LocalDate getStarDrying() {
        return starDrying;
    }

    public void setStarDrying(LocalDate starDrying) {
        this.starDrying = starDrying;
    }

    public LocalDate getEndDrying() {
        return endDrying;
    }

    public void setEndDrying(LocalDate endDrying) {
        this.endDrying = endDrying;
    }

    public BigDecimal getFinalWeight() {
        return finalWeight;
    }

    public void setFinalWeight(BigDecimal finalWeight) {
        this.finalWeight = finalWeight;
    }

    public BigDecimal getFinalLaw() {
        return finalLaw;
    }

    public void setFinalLaw(BigDecimal finalLaw) {
        this.finalLaw = finalLaw;
    }

    public String getStockSectionCode() {
        return stockSectionCode;
    }

    public void setStockSectionCode(String stockSectionCode) {
        this.stockSectionCode = stockSectionCode;
    }

    public String getInternalBatchId() {
        return internalBatchId;
    }

    public void setInternalBatchId(String internalBatchId) {
        this.internalBatchId = internalBatchId;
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

    public Long getStockId() {
        return stockId;
    }

    public void setStockId(Long stockId) {
        this.stockId = stockId;
    }
}