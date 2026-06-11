package com.sominkor.salesminerals.domain.model;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "cooperative_discount")
public class CooperativeDiscount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // surrogate PK

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "discount_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_cooperative_discount_discount"))
    private Discount discount;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cooperative_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_cooperative_discount_cooperative"))
    private Cooperative cooperative;

    @Column(name = "discount", precision = 6, scale = 3)
    private BigDecimal discountValue;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Discount getDiscount() {
        return discount;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
    }

    public Cooperative getCooperative() {
        return cooperative;
    }

    public void setCooperative(Cooperative cooperative) {
        this.cooperative = cooperative;
    }

    public BigDecimal getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(BigDecimal discountValue) {
        this.discountValue = discountValue;
    }
}
