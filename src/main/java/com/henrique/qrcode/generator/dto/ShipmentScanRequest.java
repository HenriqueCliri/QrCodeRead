package com.henrique.qrcode.generator.dto;

import jakarta.validation.constraints.NotBlank;

public record ShipmentScanRequest(@NotBlank String qrCodeContent) {
}
