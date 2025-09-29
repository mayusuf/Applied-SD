package edu.miu.cs.cs489appsd.lab1.productmgmtapp.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Product {
    private Integer productId;
    private String name;
    private LocalDate dateSupplied;
    private Integer quantityInStock;
    private BigDecimal unitPrice;

    // 1) Default constructor
    public Product() {
    }

    // 2) Partial constructor (id, name)
    public Product(Integer productId, String name) {
        this.productId = productId;
        this.name = name;
    }

    // 3) Full constructor
    public Product(Integer productId, String name, LocalDate dateSupplied,
                   Integer quantityInStock, BigDecimal unitPrice) {
        this.productId = productId;
        this.name = name;
        this.dateSupplied = dateSupplied;
        this.quantityInStock = quantityInStock;
        this.unitPrice = unitPrice;
    }

    // Getters (accessors)
    public Integer getProductId() { return productId; }
    public String getName() { return name; }
    public LocalDate getDateSupplied() { return dateSupplied; }
    public Integer getQuantityInStock() { return quantityInStock; }
    public BigDecimal getUnitPrice() { return unitPrice; }

    // Setters (mutators)
    public void setProductId(Integer productId) { this.productId = productId; }
    public void setName(String name) { this.name = name; }
    public void setDateSupplied(LocalDate dateSupplied) { this.dateSupplied = dateSupplied; }
    public void setQuantityInStock(Integer quantityInStock) { this.quantityInStock = quantityInStock; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}