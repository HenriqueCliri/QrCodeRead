package com.henrique.qrcode.generator.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.zxing.WriterException;
import com.henrique.qrcode.generator.dto.QrCodeCreateRequest;
import com.henrique.qrcode.generator.dto.QrCodeCreateResponse;
import com.henrique.qrcode.generator.dto.ShipmentResponse;
import com.henrique.qrcode.generator.dto.ShipmentScanRequest;
import com.henrique.qrcode.generator.service.ProductShipmentService;

import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/shipments")
public class ShipmentApiController {

    private final ProductShipmentService shipmentService;

    public ShipmentApiController(ProductShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @PostMapping("/qrcode")
    public ResponseEntity<QrCodeCreateResponse> generateQrCode(@Valid @RequestBody QrCodeCreateRequest request)
            throws WriterException, IOException {
        return ResponseEntity.ok(shipmentService.createProductQrCode(request));
    }

    @PostMapping("/scan")
    public ResponseEntity<ShipmentResponse> scanQrCode(@Valid @RequestBody ShipmentScanRequest request) {
        return ResponseEntity.ok(shipmentService.registerShipmentByQrCode(request.qrCodeContent()));
    }

    @GetMapping
    public ResponseEntity<List<ShipmentResponse>> listShipments() {
        return ResponseEntity.ok(shipmentService.listShipments());
    }
}
