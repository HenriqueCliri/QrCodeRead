# Web Application for Product Shipping with QR Code

This application has been developed into a complete web-based workflow for **QR Code generation and scanning**, allowing product shipments to be registered in a database.

## Features

- Generate QR Codes for products (name, code, and quantity).
- Web interface for scanning QR Codes using a camera.
- Automatically register shipments in the database when a QR Code is scanned.
- Real-time list of registered shipments.
- In-memory H2 database for local development.

## Technologies

- Java 17
- Spring Boot (Web, Thymeleaf, JPA)
- ZXing (QR Code generation)
- H2 Database
- html5-qrcode (browser/camera scanning)

## How to Run

```bash
./mvnw spring-boot:run
```

Open:

- App: `http://localhost:8080`
- H2 Console: `http://localhost:8080/h2-console`
