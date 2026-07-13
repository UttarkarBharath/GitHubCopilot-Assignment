# Fraud & Audit Service

## Overview
This service manages fraud signal evaluation, fraud alerts, and audit logging for banking transactions.

## Fraud Rules
- Amount greater than 250000
- More than 5 transfers in one minute
- Repeated failed transfers

## Audit Data Stored
- userId
- action
- serviceName
- timestamp
- status

## Database Design
- fraud_alerts: stores detected fraud alerts
- audit_logs: stores operational audit data

## Run Locally
1. Make sure PostgreSQL is running and a database named `banking_fraud_audit_db` exists.
2. Start Eureka Server first.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open:
   - Swagger UI: http://localhost:9005/api/swagger-ui.html
   - Health: http://localhost:9005/api/actuator/health
