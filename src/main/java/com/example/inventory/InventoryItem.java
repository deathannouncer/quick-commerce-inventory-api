package com.example.inventory;

import jakarta.persistence.*;

@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sku;
    private String name;
    private Integer stockQuantity;
    private Double price;

    public InventoryItem() {}

    public InventoryItem(String sku, String name, Integer stockQuantity, Double price) {
        this.sku = sku;
        this.name = name;
        this.stockQuantity = stockQuantity;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}