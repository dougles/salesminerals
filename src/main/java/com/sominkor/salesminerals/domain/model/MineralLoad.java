package com.sominkor.salesminerals.domain.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Entity
@Table(name = "mineral_load")
public class MineralLoad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "batch_id", foreignKey = @ForeignKey(name = "fk_batch"))
    private Batch batch;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dump_truck_id", foreignKey = @ForeignKey(name = "fk_dump_truck"))
    private DumpTruck dumpTruck;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "driver_id", foreignKey = @ForeignKey(name = "fk_driver"))
    private Driver driver;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "provider_id", foreignKey = @ForeignKey(name = "fk_provider"))
    private Provider provider;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cooperative_id", foreignKey = @ForeignKey(name = "fk_cooperative"))
    private Cooperative cooperative;

    @OneToMany(mappedBy = "mineralLoad", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<AgreedMineralLaw> agreedMineralLaws;


    @Column(name = "ticket_id", length = 20)
    private String ticketId;

    @Column(name = "internal_batch_id", length = 20)
    private String internalBatchId;

    @Column(name = "batch_date")
    private LocalDate batchDate;

    @Column(name = "gross_weight", precision = 9, scale = 3)
    private BigDecimal grossWeight;

    @Column(name = "net_weight", precision = 9, scale = 3)
    private BigDecimal netWeight;

    @Column(name = "dump_truck_weight", precision = 9, scale = 3)
    private BigDecimal dumpTruckWeight;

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

    public Batch getBatch() {
        return batch;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Provider getProvider() {
        return provider;
    }

    public void setProvider(Provider provider) {
        this.provider = provider;
    }

    public Cooperative getCooperative() {
        return cooperative;
    }

    public void setCooperative(Cooperative cooperative) {
        this.cooperative = cooperative;
    }

    public Set<AgreedMineralLaw> getAgreedMineralLaws() {
        return agreedMineralLaws;
    }

    public void setAgreedMineralLaws(Set<AgreedMineralLaw> agreedMineralLaws) {
        this.agreedMineralLaws = agreedMineralLaws;
    }

    public void setBatch(Batch batch) {
        this.batch = batch;
    }

    public DumpTruck getDumpTruck() {
        return dumpTruck;
    }

    public void setDumpTruck(DumpTruck dumpTruck) {
        this.dumpTruck = dumpTruck;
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
}