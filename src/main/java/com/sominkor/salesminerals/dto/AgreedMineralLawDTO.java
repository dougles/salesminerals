package com.sominkor.salesminerals.dto;

import com.sominkor.salesminerals.domain.model.Mineral;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AgreedMineralLawDTO {
    private Long id;

    private Long mineralLoadId;

    private Long mineralId;

    private MineralLoadDTO mineralLoad;

    private MineralDTO mineral;


    private String laboratoryCode;

    private BigDecimal laboratoryLaw;

    private BigDecimal providerLaw;

    private BigDecimal agreedLaw;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public AgreedMineralLawDTO(){

    }

    public AgreedMineralLawDTO(Long id,  String laboratoryCode, BigDecimal laboratoryLaw, BigDecimal providerLaw, BigDecimal agreedLaw, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.laboratoryCode = laboratoryCode;
        this.laboratoryLaw = laboratoryLaw;
        this.providerLaw = providerLaw;
        this.agreedLaw = agreedLaw;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    protected void onCreate() {
        this.createdAt = this.updatedAt = LocalDateTime.now();
    }

    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getMineralLoadId() {
        return mineralLoadId;
    }

    public void setMineralLoadId(Long mineralLoadId) {
        this.mineralLoadId = mineralLoadId;
    }

    public MineralDTO getMineral() {
        return mineral;
    }

    public void setMineral(MineralDTO mineral) {
        this.mineral = mineral;
    }

    public Long getMineralId() {
        return mineralId;
    }

    public void setMineralId(Long mineralId) {
        this.mineralId = mineralId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLaboratoryCode() {
        return laboratoryCode;
    }

    public void setLaboratoryCode(String laboratoryCode) {
        this.laboratoryCode = laboratoryCode;
    }

    public BigDecimal getLaboratoryLaw() {
        return laboratoryLaw;
    }

    public void setLaboratoryLaw(BigDecimal laboratoryLaw) {
        this.laboratoryLaw = laboratoryLaw;
    }

    public MineralLoadDTO getMineralLoad() {
        return mineralLoad;
    }

    public void setMineralLoad(MineralLoadDTO mineralLoad) {
        this.mineralLoad = mineralLoad;
    }

    public BigDecimal getProviderLaw() {
        return providerLaw;
    }

    public void setProviderLaw(BigDecimal providerLaw) {
        this.providerLaw = providerLaw;
    }

    public BigDecimal getAgreedLaw() {
        return agreedLaw;
    }

    public void setAgreedLaw(BigDecimal agreedLaw) {
        this.agreedLaw = agreedLaw;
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