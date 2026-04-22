package com.henrique.qrcode.generator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.henrique.qrcode.generator.entity.ProductShipment;

public interface ProductShipmentRepository extends JpaRepository<ProductShipment, Long> {
}
