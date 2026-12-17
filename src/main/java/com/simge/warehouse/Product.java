package com.simge.warehouse;

public class Product {

    private String name;      // ürünün adı
    private String barcode;   // barkodu
    private int stock;     // stok miktarı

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
}