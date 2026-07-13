# Service Boundaries

## 1. Auth Service
Owns:
- User registration
- Login
- Password handling
- JWT generation and validation
- Role-based access control

## 2. Customer Service
Owns:
- Customer profile data
- KYC document status
- Customer address and contact details
- Customer lifecycle events

## 3. Account Service
Owns:
- Account creation
- Account status
- Balance management
- Account statements and account metadata

## 4. Transfer Service
Owns:
- Transfer initiation
- Transfer validation
- Transaction posting
- Transfer status lifecycle

## 5. Fraud & Audit Service
Owns:
- Fraud trigger rules
- Alert generation
- Audit logs
- Investigation history

## 6. API Gateway
Owns:
- External routing
- Authentication filtering
- Request aggregation
- Logging and throttling

## 7. Eureka Server
Owns:
- Service registry
- Service discovery

## Boundary Guidelines
- Customer data must not be managed by the Account Service
- Transfer decisions must not be embedded in the Account Service
- Security concerns remain centralized in Auth and Gateway
- Fraud logic should not block core domain services from evolving independently
