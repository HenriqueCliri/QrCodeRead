# Aplicação Web de Envio de Produtos com QR Code

Esta aplicação foi evoluída para um fluxo web completo de **geração e leitura de QR Code** para registrar envios de produtos em banco de dados.

## Funcionalidades

- Geração de QR Code para um produto (nome, código e quantidade).
- Interface web para leitura de QR Code com câmera.
- Registro automático do envio no banco ao ler o QR Code.
- Lista de envios registrados em tempo real.
- Banco H2 em memória para ambiente local.

## Tecnologias

- Java 17
- Spring Boot (Web, Thymeleaf, JPA)
- ZXing (geração de QR code)
- H2 Database
- html5-qrcode (leitura via browser/câmera)

## Como executar

```bash
./mvnw spring-boot:run
```

Abra:

- App: `http://localhost:8080`
- Console H2: `http://localhost:8080/h2-console`

