# API Contracts

## Auth Service
### POST /auth/register
Registers a new user.

Request body:
```json
{
  "username": "john.doe",
  "email": "john@example.com",
  "password": "StrongPass123!"
}
```

### POST /auth/login
Authenticates a user and returns JWT.

Request body:
```json
{
  "username": "john.doe",
  "password": "StrongPass123!"
}
```

## Customer Service
### POST /customers
Creates a new customer profile.

### GET /customers/{id}
Retrieves customer details.

## Account Service
### POST /accounts
Creates a bank account for a customer.

### GET /accounts/{id}
Fetches account details.

## Transfer Service
### POST /transfers
Initiates a transfer between accounts.

### GET /transfers/{id}
Returns transfer details.

## Fraud & Audit Service
### POST /alerts
Creates fraud alert data.

### GET /audit-logs
Lists audit events.
