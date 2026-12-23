package com.simge.warehouse;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/receipts")
public class ReceiptController {

    private final ReceiptRepository receiptRepository;
    private final ProductRepository productRepository;

    public ReceiptController(ReceiptRepository receiptRepository, ProductRepository productRepository) {
        this.receiptRepository = receiptRepository;
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Receipt> getReceipts() {
        return receiptRepository.findAll();
    }

    @PostMapping
    public Receipt addReceipt(@Valid @RequestBody ReceiptRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ürün bulunamadı"));

                return receiptRepository.save(new Receipt(product, request.quantity()));
    }
}