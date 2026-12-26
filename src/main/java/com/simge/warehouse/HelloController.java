package com.simge.warehouse;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;

@RestController          // 1: bu sınıf web isteklerine cevap verir
public class HelloController {

    private final ProductRepository productRepository;

    public HelloController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/hello")    // 2: bu adrese gelen isteği bu metot karşılar
    public String hello() {
        return "Simge is back:)";   // 3: ekranda görünecek yazı
    }

@GetMapping("/depo")
 public String depo() {
        return "Depoda 5 koli var ";  
    }
          @GetMapping("/products")
    public List<Product> getProducts() {
            return productRepository.findAll(Sort.by("id"));
    }
       
        @PostMapping("/products")
    public Product addProduct( @Valid @RequestBody Product product) {
        return productRepository.save(product);
    }
}
    