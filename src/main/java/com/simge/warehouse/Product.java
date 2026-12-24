package com.simge.warehouse;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Ürün adı boş olamaz")
    private String name;

    @NotBlank(message = "Barkod boş olamaz")
    private String barcode;

    @Min(value = 0, message = "Stok negatif olamaz")
    private int stock;

    protected Product() {

    }

        public Product(String name, String barcode, int stock) {
        this.name = name;
        this.barcode = barcode;
        this.stock= stock;
    }
          public String getName() {
        return name;
    }

    public String getBarcode() {
        return barcode;
    }

    public int getStock() {
        return stock;
    }
    public Long getId() {
    return id;
}
    public void increaseStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Artış miktarı pozitif olmalı");
        }
        this.stock = this.stock + amount;
    }
}