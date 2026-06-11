package com.sominkor.salesminerals.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "agreed_mineral_law")
public class AgreedMineralLaw {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mineral_load_id", referencedColumnName = "id")
    private MineralLoad mineralLoad;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "mineral_id", referencedColumnName = "id")
    private Mineral mineral;

    @Column(name = "laboratory_code", length = 20)
    private String laboratoryCode;

    @Column(name = "laboratory_law", precision = 6, scale = 3)
    private BigDecimal laboratoryLaw;

    @Column(name = "provider_law", precision = 6, scale = 3)
    private BigDecimal providerLaw;

    @Column(name = "agreed_law", precision = 6, scale = 3)
    private BigDecimal agreedLaw;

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MineralLoad getMineralLoad() {
        return mineralLoad;
    }

    public Mineral getMineral() {
        return mineral;
    }

    public void setMineral(Mineral mineral) {
        this.mineral = mineral;
    }

    public void setMineralLoad(MineralLoad mineralLoad) {
        this.mineralLoad = mineralLoad;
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