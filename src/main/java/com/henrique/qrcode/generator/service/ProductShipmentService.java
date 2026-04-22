package com.henrique.qrcode.generator.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.henrique.qrcode.generator.dto.ProductPayload;
import com.henrique.qrcode.generator.dto.QrCodeCreateRequest;
import com.henrique.qrcode.generator.dto.QrCodeCreateResponse;
import com.henrique.qrcode.generator.dto.ShipmentResponse;
import com.henrique.qrcode.generator.entity.ProductShipment;
import com.henrique.qrcode.generator.repository.ProductShipmentRepository;

@Service
public class ProductShipmentService {

    private final ProductShipmentRepository repository;
    private final ObjectMapper objectMapper;

    public ProductShipmentService(ProductShipmentRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    public QrCodeCreateResponse createProductQrCode(QrCodeCreateRequest request) throws WriterException, IOException {
        ProductPayload payload = new ProductPayload(request.productName(), request.productCode(), request.quantity());
        String qrContent = objectMapper.writeValueAsString(payload);

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(qrContent, BarcodeFormat.QR_CODE, 300, 300);

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

        String base64 = Base64.getEncoder().encodeToString(outputStream.toByteArray());
        return new QrCodeCreateResponse(qrContent, base64);
    }

    public ShipmentResponse registerShipmentByQrCode(String qrCodeContent) {
        ProductPayload payload = parseQrCodeContent(qrCodeContent);

        ProductShipment shipment = new ProductShipment();
        shipment.setProductName(payload.productName());
        shipment.setProductCode(payload.productCode());
        shipment.setQuantity(payload.quantity());

        ProductShipment saved = repository.save(shipment);
        return toResponse(saved);
    }

    public List<ShipmentResponse> listShipments() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    private ProductPayload parseQrCodeContent(String qrCodeContent) {
        try {
            return objectMapper.readValue(qrCodeContent, ProductPayload.class);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Conteúdo do QR Code inválido.", e);
        }
    }

    private ShipmentResponse toResponse(ProductShipment shipment) {
        return new ShipmentResponse(
                shipment.getId(),
                shipment.getProductName(),
                shipment.getProductCode(),
                shipment.getQuantity(),
                shipment.getScannedAt());
    }
}
