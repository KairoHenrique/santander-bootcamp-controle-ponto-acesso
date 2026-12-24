<p align="center"><a href="README.md">🇧🇷 Português</a> · <b>🇺🇸 English</b> · <a href="README.es.md">🇪🇸 Español</a></p>

# Building a Time-Tracking and Access Control System with Spring Boot

[![status](https://img.shields.io/badge/status-delivered-success)](https://github.com/KairoHenrique/santander-bootcamp-controle-ponto-acesso)
[![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![DIO](https://img.shields.io/badge/DIO-Santander%20Bootcamp-EC008C)](https://www.dio.me/)
[![level](https://img.shields.io/badge/level-advanced-blue)](https://www.dio.me/)
[![GitHub](https://img.shields.io/badge/GitHub-KairoHenrique-181717?logo=github)](https://github.com/KairoHenrique)

## Introduction

This repository is the challenge **Building a Time-Tracking and Access Control System with Spring Boot**, from **Santander Bootcamp | Fullstack Developer** (Digital Innovation One). The lab asks for a REST API to record employee clock-ins/clock-outs and control access to company locations, using **Java**, **Spring Boot**, **Hibernate Envers**, **Lombok**, and **Swagger** documentation.

Content specialist: **Rodolfo Gomes**. Data model inspiration: [rodolfogomes/diolive](https://github.com/rodolfogomes/diolive). The code here is an independent implementation (Java 17 / Spring Boot 3), without copying the 2020 live coding session.

Deliverable: **public** GitHub repository for submission on DIO.

## Project description

The API runs at `http://localhost:8081` with an in-memory H2 database, seed data (`data.sql`), and Swagger. The main flow is: register work schedule, company, access level, and user → **clock in** → **clock out** (calculation of worked hours and time bank) → check whether the user is allowed to enter a **location**.

Hibernate Envers audits `Usuario`, `Empresa`, `JornadaTrabalho`, `NivelAcesso`, and `CategoriaUsuario` (`*_AUD` tables + `REVINFO`).

### Covered requirements

| Lab item | Where |
|---|---|
| Clock-in registration | `POST /api/v1/usuarios/{id}/entrada` |
| Clock-out registration | `PUT /api/v1/movimentacoes/{id}/saida` |
| Restricted area access control | `GET /api/v1/localidades/{id}/acesso?usuarioId=` |
| Hibernate Envers | `@Audited` entities |
| Lombok | entities, services, controllers |
| Swagger / OpenAPI | `http://localhost:8081/swagger-ui.html` |

## Overall project structure

```
santander-bootcamp-controle-ponto-acesso/
├── README.md
├── pom.xml
├── mvnw / mvnw.cmd
├── src/main/java/com/kairohenrique/pontoacesso/
│   ├── PontoAcessoApplication.java
│   ├── config/          # OpenAPI
│   ├── controller/      # REST /api/v1
│   ├── dto/
│   ├── entity/          # JPA + Envers
│   ├── exception/
│   ├── repository/
│   └── service/
├── src/main/resources/
│   ├── application.yml
│   └── data.sql
└── src/test/java/       # contextLoads + time-tracking rules
```

## Implementation

```mermaid
flowchart LR
    swagger["Swagger UI :8081"] --> api["Controllers /api/v1"]
    api --> services["Services"]
    services --> jpa["Spring Data JPA"]
    jpa --> h2["H2 mem pontoacesso"]
    jpa --> envers["Envers *_AUD"]
    entrada["POST .../entrada"] --> mov["Movimentacao"]
    saida["PUT .../saida"] --> mov
    saida --> banco["BancoHoras"]
    acesso["GET localidades/acesso"] --> nivel["NivelAcesso x Localidade"]
```

1. **Catalogs** — work schedule, category, company, access level, location, date type, calendar, occurrence.
2. **User** — linked to company, work schedule, and access level; logs include only `id` (no name/CNPJ).
3. **Time tracking** — one open clock-in at a time (409 on duplicate attempts); clock-out calculates `periodo` in hours.
4. **Access** — location requires a `NivelAcesso`; the API returns whether the user is authorized.

Business errors and 404 responses are returned in JSON, **without a stack trace**.

## Demo

```powershell
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.20.101-hotspot"
.\mvnw.cmd spring-boot:run
```

Then:

- Swagger: http://localhost:8081/swagger-ui.html
- H2: http://localhost:8081/h2-console — JDBC `jdbc:h2:mem:pontoacesso`, user `sa`, empty password

```bash
curl -X POST http://localhost:8081/api/v1/usuarios/1/entrada
curl -X PUT  http://localhost:8081/api/v1/movimentacoes/1/saida
curl "http://localhost:8081/api/v1/localidades/1/acesso?usuarioId=1"
```

### Tests

```powershell
.\mvnw.cmd test
```

## Test environment

- **Processor:** AMD Ryzen 7 5700X (8 cores / 16 threads)
- **RAM:** 32 GB
- **Operating system:** Microsoft Windows 11 Pro (build 26200)
- **JDK:** Microsoft Build of OpenJDK 17

## Technologies used

`Java 17` · `Spring Boot 3.3.5` · `Spring Data JPA` · `Hibernate Envers` · `H2` · `springdoc-openapi` · `Lombok` · `Maven` · GitHub

DIO Lab: *Construindo um Sistema de Controle de Ponto e Acesso com Spring Boot* (Rodolfo Gomes).

## Author

Individual challenge from Santander Bootcamp | Fullstack Developer.

| |
|---|
| [![Kairo Henrique](https://github.com/KairoHenrique.png?size=120)](https://github.com/KairoHenrique) |
| **Kairo Henrique Ferreira Martins** |
| [github.com/KairoHenrique](https://github.com/KairoHenrique) |
