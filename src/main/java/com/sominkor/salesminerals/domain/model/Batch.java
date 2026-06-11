package com.sominkor.salesminerals.domain.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "batch")
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "section_id", foreignKey = @ForeignKey(name = "fk_stock"))
    private Section  section;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mineral_id", foreignKey = @ForeignKey(name = "fk_mineral"))
    private Mineral mineral;

    @Column(name = "stock_section_code", length = 20, nullable = false)
    private String stockSectionCode;

    @Column(name = "code_counter", nullable = false, length = 50)
    private String codeCounter;

    @Column(nullable = false)
    private Byte status = 0; // def

    @Column(name = "creation_date")
    private LocalDate creationDate;

    @Column(name = "start_process")
    private LocalDate startProcess;

    @Column(name = "end_process")
    private LocalDate endProcess;

    @Column(name = "start_drying")
    private LocalDate starDrying;

    @Column(name = "end_drying")
    private LocalDate endDrying;

    @Column(name = "final_weight", precision = 6, scale = 3)
    private BigDecimal finalWeight;

    @Column(name = "final_law", precision = 6, scale = 3)
    private BigDecimal finalLaw;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Section getSection() {
        return section;
    }

    public void setSection(Section section) {
        this.section = section;
    }

    public Mineral getMineral() {
        return mineral;
    }

    public void setMineral(Mineral mineral) {
        this.mineral = mineral;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStockSectionCode() {
        return stockSectionCode;
    }

    public void setStockSectionCode(String stockSectionCode) {
        this.stockSectionCode = stockSectionCode;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public LocalDate getStartProcess() {
        return startProcess;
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

    public String getCodeCounter() {
        return codeCounter;
    }

    public void setCodeCounter(String codeCounter) {
        this.codeCounter = codeCounter;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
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