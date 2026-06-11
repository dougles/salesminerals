package com.sominkor.salesminerals.dto;


import java.time.LocalDateTime;



public class CooperativeDTO {

    
    
    private Long id;

    
    private String name;

    
    private String nim;

    
    private String area;

    
    private String town;

    
    private String townCode;

    
    private String location;

    
    private String regionalFederation;

    
    private String insurance;

    
    private String nit;

    
    private Short status = 1;

    
           
    private LocalDateTime createdAt;

    
           
    private LocalDateTime updatedAt;

    // --- Lifecycle hooks for automatic timestamps ---
    
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    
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
}
