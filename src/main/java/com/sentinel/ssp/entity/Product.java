package com.sentinel.ssp.entity;

import com.sentinel.ssp.enums.ProductStatus;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Objects;

@Entity
@Table (name = "product")   // tabela no banco
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String url;
    private BigDecimal targetPrice;
    private String email;

    public Product() {
    }

    public Product(Long id, String name, String url, BigDecimal targetPrice, String email, Instant createdAt, Instant updatedAt, ProductStatus status) {
        this.id = id;
        this.name = name;
        this.url = url;
        this.targetPrice = targetPrice;
        this.email = email;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    @CreationTimestamp  //Preenche automaticamente no momento do insert
    @Column(updatable = false)
    private Instant createdAt;

    @UpdateTimestamp //Atualiza automaticamente sempre que a entidade passar por update
    private Instant updatedAt;

    @Enumerated(EnumType.STRING)
    private ProductStatus status;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL)
    private List<PriceHistory> history;

    public Long getId() {
        return id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public BigDecimal getTargetPrice() {
        return targetPrice;
    }

    public void setTargetPrice(BigDecimal targetPrice) {
        this.targetPrice = targetPrice;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public void setStatus(ProductStatus status) {
        this.status = status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public List<PriceHistory> getHistory() {
        return history;
    }

    public void setHistory(List<PriceHistory> history) {
        this.history = history;
    }








}
