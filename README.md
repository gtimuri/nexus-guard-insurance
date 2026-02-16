````markdown
# Nexus Guard Insurance: Travel Premium Calculator

![Java](https://img.shields.io/badge/Java-24-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.5.3-brightgreen?style=flat-square&logo=springboot)
![License](https://img.shields.io/badge/License-MIT-blue.svg?style=flat-square)

---

## Overview

**Nexus Guard Insurance** is a full-stack web application for calculating travel insurance premiums.

Built with **Java 24** and **Spring Boot 3.5.3**, the system provides:

- A configurable underwriting engine for premium calculation  
- Web UI for manual policy creation  
- REST API for third-party integrations  
- Background jobs for agreement export  
- Flexible business-rule toggles via properties  

The project demonstrates clean layered architecture, modular business logic, and scalable API design.

---

## Key Features

### Supported Insurance Risks

- **TRAVEL_MEDICAL** – Medical expenses coverage  
- **TRAVEL_CANCELLATION** – Trip cancellation protection  
- **TRAVEL_EVACUATION** – Emergency evacuation services  
- **TRAVEL_SPORT_ACTIVITIES** – Coverage for sports and high-risk activities  
- **TRAVEL_THIRD_PARTY_LIABILITY** – Personal liability insurance  
- **TRAVEL_LOSS_BAGGAGE** – Baggage loss and damage protection  

---

### Premium Calculation Engine

The underwriting system calculates premiums using dynamic risk parameters.

#### Medical Coverage Factors

- Trip duration  
- Destination country base rate  
- Applicant age coefficient  
- Selected medical limit level (`10k`, `15k`, `50k`, `100k`)  

#### Cancellation Coverage Factors

- Total trip cost  
- Applicant age  
- Destination safety risk coefficient  

The calculation logic is modular and can be enabled or disabled via configuration flags.

---

## Interfaces & Endpoints

### Web UI

| Version | Description | URL |
|----------|-------------|------|
| V1 | Single traveler | `http://localhost:8080/insurance/travel/web/v1` |
| V2 | Multi-traveler / group policy | `http://localhost:8080/insurance/travel/web/v2` |

---

### REST API

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/insurance/travel/api/v1/` | Create agreement (single person) |
| POST | `/insurance/travel/api/v2/` | Create agreement (group) |
| GET  | `/insurance/travel/internal/{uuid}` | Retrieve agreement by UUID |

---

## Tech Stack

### Backend
- Java 24 (OpenJDK)
- Spring Boot 3.5.3
- Spring Validation

### Persistence
- Spring Data JPA
- Hibernate

### Database
- H2 (Development / In-memory)
- MySQL (Production-ready)

### Migrations
- Liquibase

### Frontend
- Thymeleaf Templates

### Testing
- JUnit 5
- Mockito

### Utilities
- Lombok

---

## Project Architecture

```text
src/main/java/
├── core/
│   ├── api/              # API interfaces & contracts
│   ├── domain/           # JPA entities
│   ├── repositories/     # Data access layer
│   ├── services/         # Business services
│   ├── underwriting/     # Premium calculation engine
│   └── validations/      # Business rule validations
├── dto/                  # DTOs (v1/v2)
├── rest/                 # REST controllers
├── web/                  # Web controllers (Thymeleaf)
└── jobs/                 # Background tasks & XML exporters
```

Architecture follows a clear separation of concerns:

- Domain-driven business logic  
- REST and Web layers isolated from core engine  
- Configurable underwriting modules  
- Independent validation components  

---

## Quick Start

### Prerequisites

- Java 24+
- Gradle 8.14+

---

### Clone Repository

```bash
git clone https://github.com/gtimuri/nexus-guard-insurance.git
cd nexus-guard-insurance
```

---

### Run Application

```bash
./gradlew bootRun
```

---

### Open in Browser

```
http://localhost:8080/insurance/travel/web/v1
```

---

## Configuration

The application supports multiple profiles.

- **H2** is used by default for development  
- **MySQL** can be configured for production  

Main configuration file:

```
src/main/resources/application.properties
```

---

### Business Logic Toggles

```properties
# Enable / Disable medical limit coefficient
medical.risk.limit.level.enabled=true

# Enable / Disable age coefficient
medical.risk.age.coefficient.enabled=true

# XML export job configuration
agreement.xml.exporter.job.enabled=true
agreement.xml.exporter.job.path=./export/agreements
```

These toggles allow enabling/disabling underwriting components without modifying the codebase.

---

## API Usage Example (V2 – Group Policy)

```bash
curl -X POST http://localhost:8080/insurance/travel/api/v2/ \
  -H "Content-Type: application/json" \
  -d '{
    "agreementDateFrom": "2026-07-01",
    "agreementDateTo": "2026-07-10",
    "country": "SPAIN",
    "selected_risks": ["TRAVEL_MEDICAL"],
    "persons": [
      {
        "personFirstName": "John",
        "personLastName": "Doe",
        "personBirthDate": "1990-01-01",
        "medicalRiskLimitLevel": "LEVEL_10000"
      }
    ]
  }'
```

---

## Development Highlights

- Modular underwriting architecture  
- Clean layered structure  
- Versioned REST API (v1 / v2)  
- Configurable risk coefficients  
- XML export background processing  
- Unit-tested service layer  

---

## License

This project is licensed under the MIT License.

---

## Author

Developed by **gtimuri**
````
