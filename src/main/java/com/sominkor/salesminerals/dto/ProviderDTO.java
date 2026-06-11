package com.sominkor.salesminerals.dto;


import java.time.LocalDateTime;

public class ProviderDTO {

    private Long id;

    private String ci;

    private String contactName;

    private String email;

    private String phoneNumber;


    private Byte status = 0; // default value set manually (DB default doesn't apply when inserting via JPA)

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public ProviderDTO(){

    }

    public ProviderDTO(Long id, String ci, String contactName, String email, String phoneNumber, Byte status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.ci = ci;
        this.contactName = contactName;
        this.email = email;
        this.phoneNumber = phoneNumber;

        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Automatically handle timestamps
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


    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCi() {
        return ci;
    }

    public void setCi(String ci) {
        this.ci = ci;
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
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