package com.simge.warehouse;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;

@Entity
public class Receipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Product product;

    @Min(value = 1, message = "Adet en az 1 olmalı")
    private int quantity;

    private LocalDateTime receivedAt;

    protected Receipt() {
    }

    public Receipt(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.receivedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }
}