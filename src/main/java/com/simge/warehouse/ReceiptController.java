package com.simge.warehouse;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;
import org.springframework.data.domain.Sort;


@RestController
@RequestMapping("/receipts")
public class ReceiptController {

    private final ReceiptRepository receiptRepository;
    private final ProductRepository productRepository;
    private final ReceiptService receiptService;                     // YENİ

    public ReceiptController(ReceiptRepository receiptRepository,
                             ProductRepository productRepository,
                             ReceiptService receiptService) {        // YENİ
        this.receiptRepository = receiptRepository;
        this.productRepository = productRepository;
        this.receiptService = receiptService;                        // YENİ
    }

    @GetMapping
    public List<Receipt> getReceipts() {
               return receiptRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    @PostMapping
    public Receipt addReceipt(@Valid @RequestBody ReceiptRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ürün bulunamadı"));

        return receiptRepository.save(new Receipt(product, request.quantity()));
    }

       @PutMapping("/{id}/approve")
    public Receipt approveReceipt(@PathVariable Long id) {
        return receiptService.approve(id);
    }      
}          