
package com.example.oms.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class Product {
    @Id @GeneratedValue
    private UUID id;
    private String name;
    private double price;
    private int stock;
    private boolean active = true;

    public UUID getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
