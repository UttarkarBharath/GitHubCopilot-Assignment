# ER Diagrams

## 1. Auth Service ER
```mermaid
erDiagram
    USER ||--o{ ROLE : has
    USER {
        UUID id PK
        string username
        string email
        string passwordHash
        boolean enabled
        datetime createdAt
    }
    ROLE {
        UUID id PK
        string name
    }
```

## 2. Customer Service ER
```mermaid
erDiagram
    CUSTOMER ||--o{ ADDRESS : has
    CUSTOMER ||--o{ KYC_DOCUMENT : has
    CUSTOMER {
        UUID id PK
        string firstName
        string lastName
        string phone
        string email
        string nationalId
        string status
    }
    ADDRESS {
        UUID id PK
        string street
        string city
        string country
        string postalCode
    }
    KYC_DOCUMENT {
        UUID id PK
        string type
        string fileUrl
        string status
    }
```

## 3. Account Service ER
```mermaid
erDiagram
    CUSTOMER ||--o{ ACCOUNT : owns
    ACCOUNT ||--o{ ACCOUNT_TRANSACTION : has
    ACCOUNT {
        UUID id PK
        UUID customerId
        string accountNumber
        string accountType
        decimal balance
        string status
    }
    ACCOUNT_TRANSACTION {
        UUID id PK
        UUID accountId
        decimal amount
        string type
        string description
        datetime createdAt
    }
```

## 4. Transfer Service ER
```mermaid
erDiagram
    TRANSFER {
        UUID id PK
        UUID fromAccountId
        UUID toAccountId
        decimal amount
        string status
        string referenceNumber
        datetime createdAt
    }
```

## 5. Fraud & Audit Service ER
```mermaid
erDiagram
    ALERT {
        UUID id PK
        UUID customerId
        string riskLevel
        string reason
        datetime createdAt
    }
    AUDIT_LOG {
        UUID id PK
        UUID actorId
        string action
        string entityType
        UUID entityId
        datetime createdAt
    }
```
