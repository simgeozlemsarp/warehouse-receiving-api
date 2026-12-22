package com.simge.warehouse;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;      // ürünün adı
    private String barcode;   // barkodu
    private int stock;     // stok miktarı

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
}