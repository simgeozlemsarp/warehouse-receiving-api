package com.simge.warehouse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController          // 1: bu sınıf web isteklerine cevap verir
public class HelloController {

    @GetMapping("/hello")    // 2: bu adrese gelen isteği bu metot karşılar
    public String hello() {
        return "Simge is back:)";   // 3: ekranda görünecek yazı
    }

@GetMapping("/depo")
 public String depo() {
        return "Depoda 5 koli var ";  
    }
      @GetMapping("/products")
    public List<Product> getProducts() {        // görevli elinde ne getiriyor?
        return List.of(                  // tepsiye diz:
            new Product("kalem", "123456789", 50),    // 1. yemek
            new Product("defter","2323223", 15),      // 2. yemek: defter
            new Product("silgi","5454545454", 80)       // 3. yemek: silgi
        );
    }
}