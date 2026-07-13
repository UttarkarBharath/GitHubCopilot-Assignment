# High Level Architecture

## Architecture Style
The platform uses a microservices architecture with independent services, clear service boundaries, and centralized API access.

## Core Components
1. Client Layer
   - Web application
   - Mobile application
   - Admin portal

2. API Gateway
   - Central ingress for all client requests
   - Routing to backend services
   - Authentication and authorization enforcement
   - Rate limiting and request logging

3. Service Registry
   - Eureka server for service discovery

4. Microservices
   - Auth Service
   - Customer Service
   - Account Service
   - Transfer Service
   - Fraud & Audit Service

5. Data Layer
   - Each service owns its own PostgreSQL database
   - Shared contract between services is exposed via APIs

## Mermaid Diagram
```mermaid
flowchart TD
    Client[Client App / Mobile / Admin] --> Gateway[API Gateway]
    Gateway --> Auth[Auth Service]
    Gateway --> Customer[Customer Service]
    Gateway --> Account[Account Service]
    Gateway --> Transfer[Transfer Service]
    Gateway --> Fraud[Fraud & Audit Service]
    Auth --> Eureka[Eureka Server]
    Customer --> Eureka
    Account --> Eureka
    Transfer --> Eureka
    Fraud --> Eureka
    Auth --> DB1[(Auth DB)]
    Customer --> DB2[(Customer DB)]
    Account --> DB3[(Account DB)]
    Transfer --> DB4[(Transfer DB)]
    Fraud --> DB5[(Fraud/Audit DB)]
```

## Design Principles
- Loose coupling between services
- Independent deployment and scaling
- Domain-driven ownership
- Secure service-to-service communication
- Observable and auditable systems
