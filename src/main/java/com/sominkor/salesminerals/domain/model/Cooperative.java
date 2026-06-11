package com.sominkor.salesminerals.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cooperative")
public class Cooperative {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // BIGSERIAL in PostgreSQL
    private Long id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "nim", nullable = false, length = 20)
    private String nim;

    @Column(name = "area", length = 150)
    private String area;

    @Column(name = "town", length = 150)
    private String town;

    @Column(name = "town_code", length = 150)
    private String townCode;

    @Column(name = "location", length = 150)
    private String location;

    @Column(name = "regional_federation", length = 150)
    private String regionalFederation;

    @Column(name = "insurance", length = 150)
    private String insurance;

    @Column(name = "nit", length = 50)
    private String nit;

    @Column(name = "status", nullable = false)
    private Short status = 1;

    @Column(name = "created_at", updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt;

    @Column(name = "updated_at",
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt;

    // 🔹 Relationship with CooperativeDiscount
    @OneToMany(mappedBy = "cooperative", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CooperativeDiscount> cooperativeDiscounts = new HashSet<>();

    // --- Lifecycle hooks for automatic timestamps ---
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // --- Getters & Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public String getTownCode() {
        return townCode;
    }

    public void setTownCode(String townCode) {
        this.townCode = townCode;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRegionalFederation() {
        return regionalFederation;
    }

    public void setRegionalFederation(String regionalFederation) {
        this.regionalFederation = regionalFederation;
    }

    public String getInsurance() {
        return insurance;
    }

    public void setInsurance(String insurance) {
        this.insurance = insurance;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public Short getStatus() {
        return status;
    }

    public void setStatus(Short status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Set<CooperativeDiscount> getCooperativeDiscounts() {
        return cooperativeDiscounts;
    }

    public void setCooperativeDiscounts(Set<CooperativeDiscount> cooperativeDiscounts) {
        this.cooperativeDiscounts = cooperativeDiscounts;
    }
}
