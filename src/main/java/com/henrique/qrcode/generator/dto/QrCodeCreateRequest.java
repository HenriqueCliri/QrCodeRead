package com.henrique.qrcode.generator.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record QrCodeCreateRequest(
        @NotBlank String productName,
        @NotBlank String productCode,
        @Min(1) Integer quantity) {
}
