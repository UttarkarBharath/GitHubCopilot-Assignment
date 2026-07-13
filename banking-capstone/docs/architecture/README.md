# Digital Banking Platform Architecture Design

This document set captures the first architecture phase for the banking capstone project.

## Overview
The solution is designed as a modular microservices platform for digital banking with the following capabilities:
- Customer onboarding and KYC
- Customer profile management
- Account management
- Fund transfer processing
- Transaction history
- Fraud detection and audit logging
- Authentication and authorization

## Technology Stack
- Java 21
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Spring Security
- JWT
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Maven
- Swagger
- JUnit 5
- Mockito

## Service Catalog
| Service | Responsibility | Database |
| --- | --- | --- |
| banking-eureka-server | Service discovery | none |
| auth-service | User authentication and JWT issuance | PostgreSQL |
| customer-service | Customer onboarding and profile management | PostgreSQL |
| account-service | Savings/current account lifecycle and balances | PostgreSQL |
| transfer-service | Funds transfer orchestration and ledger updates | PostgreSQL |
| fraud-audit-service | Fraud alerts and audit logs | PostgreSQL |
| api-gateway | Entry point, routing, security, throttling | none |

## Document Index
- [High Level Architecture](high-level-architecture.md)
- [Service Boundaries](service-boundaries.md)
- [Database Per Service](database-per-service.md)
- [ER Diagrams](er-diagrams.md)
- [Service Communication](service-communication.md)
- [API Contracts](api-contracts.md)
- [Package Structures](package-structures.md)
- [Sequence Flows](sequence-flows.md)
- [Security Design](security-design.md)
