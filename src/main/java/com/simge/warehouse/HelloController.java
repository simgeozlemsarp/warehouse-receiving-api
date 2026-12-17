package com.simge.warehouse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @GetMapping("/products")                  // 1: müşteri ne isteyecek?
    public Product getProduct() {
        return new Product("kalem", "123456789", 50);   // 2: aşçıya malzemeleri ver
    }
}