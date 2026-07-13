# Database Per Service

Each service owns its own PostgreSQL database to preserve autonomy and simplify future scaling.

## Database Mapping
| Service | Database Name | Purpose |
| --- | --- | --- |
| auth-service | banking_auth_db | Users, roles, refresh tokens, login metadata |
| customer-service | banking_customer_db | Customers, KYC, addresses, contacts |
| account-service | banking_account_db | Accounts, balances, account types |
| transfer-service | banking_transfer_db | Transfers, transaction records, statuses |
| fraud-audit-service | banking_fraud_audit_db | Rules, alerts, audit events |

## Data Ownership Rules
- Auth Service owns authentication credentials and JWT metadata
- Customer Service owns customer identity and onboarding records
- Account Service owns financial account state
- Transfer Service owns movement of funds and transaction state
- Fraud & Audit Service owns suspicious event tracking and audit trail data

## Why This Design
- Reduces coupling between services
- Avoids distributed transactions for core business flows
- Enables independent schema evolution
- Improves resilience and scalability

## Notes on Consistency
For cross-service operations, the platform uses:
- synchronous API calls where strong consistency is needed
- event-based or audit-style updates for non-critical follow-up actions
