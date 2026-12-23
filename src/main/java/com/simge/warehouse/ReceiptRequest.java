package com.simge.warehouse;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ReceiptRequest(
        @NotNull(message = "Ürün seçilmeli") Long productId,
        @Min(value = 1, message = "Adet en az 1 olmalı") int quantity
) {
}
