<p align="center"><a href="README.md">🇧🇷 Português</a> · <a href="README.en.md">🇺🇸 English</a> · <b>🇪🇸 Español</b></p>

# Construyendo un Sistema de Control Horario y de Acceso con Spring Boot

[![estado](https://img.shields.io/badge/estado-entregado-success)](https://github.com/KairoHenrique/santander-bootcamp-controle-ponto-acesso)
[![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![DIO](https://img.shields.io/badge/DIO-Santander%20Bootcamp-EC008C)](https://www.dio.me/)
[![nivel](https://img.shields.io/badge/nivel-avanzado-blue)](https://www.dio.me/)
[![GitHub](https://img.shields.io/badge/GitHub-KairoHenrique-181717?logo=github)](https://github.com/KairoHenrique)

## Introducción

Este repositorio es el desafío **Construyendo un Sistema de Control Horario y de Acceso con Spring Boot**, del **Santander Bootcamp | Fullstack Developer** (Digital Innovation One). El laboratorio solicita una API REST para registrar entradas/salidas de colaboradores y controlar el acceso a ubicaciones de la empresa, con **Java**, **Spring Boot**, **Hibernate Envers**, **Lombok** y documentación **Swagger**.

Especialista del contenido: **Rodolfo Gomes**. Inspiración del modelo de datos: [rodolfogomes/diolive](https://github.com/rodolfogomes/diolive). El código aquí presente es una implementación propia (Java 17 / Spring Boot 3), sin copiar el live coding de 2020.

Entrega: repositorio **público** en GitHub para su envío en DIO.

## Descripción del proyecto

La API se inicia en `http://localhost:8081` con H2 en memoria, datos iniciales (`data.sql`) y Swagger. El flujo principal es: registrar jornada, empresa, nivel de acceso y usuario → marcar **entrada** → marcar **salida** (cálculo del período en horas y banco de horas) → consultar si el usuario puede ingresar a una **ubicación**.

Hibernate Envers audita `Usuario`, `Empresa`, `JornadaTrabalho`, `NivelAcesso` y `CategoriaUsuario` (tablas `*_AUD` + `REVINFO`).

### Requisitos cubiertos

| Elemento del laboratorio | Dónde |
|---|---|
| Registro de entrada | `POST /api/v1/usuarios/{id}/entrada` |
| Registro de salida | `PUT /api/v1/movimentacoes/{id}/saida` |
| Control de acceso a área restringida | `GET /api/v1/localidades/{id}/acesso?usuarioId=` |
| Hibernate Envers | entidades `@Audited` |
| Lombok | entidades, services, controllers |
| Swagger / OpenAPI | `http://localhost:8081/swagger-ui.html` |

## Estructura general del proyecto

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
└── src/test/java/       # contextLoads + reglas de control horario
```

## Implementación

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

1. **Catálogos** — jornada, categoría, empresa, nivel de acceso, ubicación, tipo de fecha, calendario, incidencia.
2. **Usuario** — vinculado a empresa, jornada y nivel; logs solo con `id` (sin nombre/CNPJ).
3. **Registro horario** — una entrada abierta a la vez (409 si se intenta duplicar); la salida calcula `periodo` en horas.
4. **Acceso** — la ubicación exige un `NivelAcesso`; la API responde si el usuario está autorizado.

Los errores de negocio y los 404 se devuelven en JSON, **sin stack trace**.

## Demostración

```powershell
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.20.101-hotspot"
.\mvnw.cmd spring-boot:run
```

Luego:

- Swagger: http://localhost:8081/swagger-ui.html
- H2: http://localhost:8081/h2-console — JDBC `jdbc:h2:mem:pontoacesso`, usuario `sa`, contraseña vacía

```bash
curl -X POST http://localhost:8081/api/v1/usuarios/1/entrada
curl -X PUT  http://localhost:8081/api/v1/movimentacoes/1/saida
curl "http://localhost:8081/api/v1/localidades/1/acesso?usuarioId=1"
```

### Pruebas

```powershell
.\mvnw.cmd test
```

## Entorno de pruebas

- **Procesador:** AMD Ryzen 7 5700X (8 núcleos / 16 hilos)
- **Memoria RAM:** 32 GB
- **Sistema operativo:** Microsoft Windows 11 Pro (compilación 26200)
- **JDK:** Microsoft Build of OpenJDK 17

## Recursos utilizados

`Java 17` · `Spring Boot 3.3.5` · `Spring Data JPA` · `Hibernate Envers` · `H2` · `springdoc-openapi` · `Lombok` · `Maven` · GitHub

Lab DIO: *Construindo um Sistema de Controle de Ponto e Acesso com Spring Boot* (Rodolfo Gomes).

## Autor

Desafío individual de Santander Bootcamp | Fullstack Developer.

| |
|---|
| [![Kairo Henrique](https://github.com/KairoHenrique.png?size=120)](https://github.com/KairoHenrique) |
| **Kairo Henrique Ferreira Martins** |
| [github.com/KairoHenrique](https://github.com/KairoHenrique) |
