# Service Communication Diagram

## Communication Pattern
The platform uses a combination of:
- synchronous REST calls for direct request-response operations
- asynchronous event-driven communication for auditing and fraud follow-up

## Flow Overview
1. Client sends request to API Gateway
2. Gateway routes the request to the relevant service
3. Services interact through REST APIs or internal events
4. Fraud and audit service receives relevant events for monitoring

## Example Flow
```mermaid
sequenceDiagram
    participant Client
    participant Gateway as API Gateway
    participant Auth as Auth Service
    participant Customer as Customer Service
    participant Account as Account Service
    participant Transfer as Transfer Service
    participant Fraud as Fraud & Audit Service

    Client->>Gateway: Login / Request
    Gateway->>Auth: Authenticate
    Auth-->>Gateway: JWT
    Gateway->>Customer: Create Customer
    Customer-->>Gateway: Customer Created
    Gateway->>Account: Create Account
    Account-->>Gateway: Account Created
    Gateway->>Transfer: Transfer Funds
    Transfer->>Fraud: Emit transfer event
    Fraud-->>Transfer: Alert / Audit Record
```
