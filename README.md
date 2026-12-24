<p align="center"><b>🇧🇷 Português</b> · <a href="README.en.md">🇺🇸 English</a> · <a href="README.es.md">🇪🇸 Español</a></p>

# Construindo um Sistema de Controle de Ponto e Acesso com Spring Boot

[![status](https://img.shields.io/badge/status-entregue-success)](https://github.com/KairoHenrique/santander-bootcamp-controle-ponto-acesso)
[![Java](https://img.shields.io/badge/Java-17-orange?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![DIO](https://img.shields.io/badge/DIO-Santander%20Bootcamp-EC008C)](https://www.dio.me/)
[![nível](https://img.shields.io/badge/nível-avançado-blue)](https://www.dio.me/)
[![GitHub](https://img.shields.io/badge/GitHub-KairoHenrique-181717?logo=github)](https://github.com/KairoHenrique)

## Introdução

Este repositório é o desafio **Construindo um Sistema de Controle de Ponto e Acesso com Spring Boot**, do **Santander Bootcamp | Fullstack Developer** (Digital Innovation One). O lab pede uma API REST para registrar entrada/saída de colaboradores e controlar o acesso a localidades da empresa, com **Java**, **Spring Boot**, **Hibernate Envers**, **Lombok** e documentação **Swagger**.

Especialista do conteúdo: **Rodolfo Gomes**. Inspiração do modelo de dados: [rodolfogomes/diolive](https://github.com/rodolfogomes/diolive). O código daqui é implementação própria (Java 17 / Spring Boot 3), sem copiar o live coding de 2020.

Entrega: repositório **público** no GitHub para submissão na DIO.

## Descrição do projeto

A API sobe em `http://localhost:8081` com H2 em memória, dados iniciais (`data.sql`) e Swagger. O fluxo principal é: cadastrar jornada, empresa, nível de acesso e usuário → bater **entrada** → bater **saída** (cálculo de período em horas e banco de horas) → consultar se o usuário pode entrar em uma **localidade**.

Hibernate Envers audita `Usuario`, `Empresa`, `JornadaTrabalho`, `NivelAcesso` e `CategoriaUsuario` (tabelas `*_AUD` + `REVINFO`).

### Requisitos cobertos

| Item do lab | Onde |
|---|---|
| Registro de entrada | `POST /api/v1/usuarios/{id}/entrada` |
| Registro de saída | `PUT /api/v1/movimentacoes/{id}/saida` |
| Controle de acesso a área restrita | `GET /api/v1/localidades/{id}/acesso?usuarioId=` |
| Hibernate Envers | entidades `@Audited` |
| Lombok | entidades, services, controllers |
| Swagger / OpenAPI | `http://localhost:8081/swagger-ui.html` |

## Estrutura geral do projeto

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
└── src/test/java/       # contextLoads + regras de ponto
```

## Implementação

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

1. **Catálogos** — jornada, categoria, empresa, nível de acesso, localidade, tipo de data, calendário, ocorrência.
2. **Usuário** — ligado a empresa, jornada e nível; logs só com `id` (sem nome/CNPJ).
3. **Ponto** — uma entrada aberta por vez (409 se tentar duplicar); saída calcula `periodo` em horas.
4. **Acesso** — localidade exige um `NivelAcesso`; a API responde se o usuário está autorizado.

Erros de negócio e 404 saem em JSON, **sem stack trace**.

## Demonstração

```powershell
$env:JAVA_HOME = "C:\Program Files\Microsoft\jdk-17.0.20.101-hotspot"
.\mvnw.cmd spring-boot:run
```

Depois:

- Swagger: http://localhost:8081/swagger-ui.html
- H2: http://localhost:8081/h2-console — JDBC `jdbc:h2:mem:pontoacesso`, usuário `sa`, senha vazia

```bash
curl -X POST http://localhost:8081/api/v1/usuarios/1/entrada
curl -X PUT  http://localhost:8081/api/v1/movimentacoes/1/saida
curl "http://localhost:8081/api/v1/localidades/1/acesso?usuarioId=1"
```

### Testes

```powershell
.\mvnw.cmd test
```

## Ambiente de teste

- **Processador:** AMD Ryzen 7 5700X (8 núcleos / 16 threads)
- **Memória RAM:** 32 GB
- **Sistema operacional:** Microsoft Windows 11 Pro (build 26200)
- **JDK:** Microsoft Build of OpenJDK 17

## Recursos utilizados

`Java 17` · `Spring Boot 3.3.5` · `Spring Data JPA` · `Hibernate Envers` · `H2` · `springdoc-openapi` · `Lombok` · `Maven` · GitHub

Lab DIO: *Construindo um Sistema de Controle de Ponto e Acesso com Spring Boot* (Rodolfo Gomes).

## Autor

Desafio individual do Santander Bootcamp | Fullstack Developer.

| |
|---|
| [![Kairo Henrique](https://github.com/KairoHenrique.png?size=120)](https://github.com/KairoHenrique) |
| **Kairo Henrique Ferreira Martins** |
| [github.com/KairoHenrique](https://github.com/KairoHenrique) |
