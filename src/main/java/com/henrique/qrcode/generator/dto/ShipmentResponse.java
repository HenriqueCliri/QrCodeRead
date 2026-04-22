package com.henrique.qrcode.generator.dto;

import java.time.LocalDateTime;

public record ShipmentResponse(Long id, String productName, String productCode, Integer quantity, LocalDateTime scannedAt) {
}
