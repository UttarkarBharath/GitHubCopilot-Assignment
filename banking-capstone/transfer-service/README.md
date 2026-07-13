# Transfer Service

## Overview
This service manages fund transfers, transaction history, balance checks, beneficiary validation, and duplicate request prevention.

## Features
- Fund transfer
- Transaction history
- Beneficiary validation
- Balance validation
- Daily transfer limit enforcement
- Duplicate request prevention
- Eureka service discovery integration
- Swagger documentation

## Run Locally
1. Make sure PostgreSQL is running and a database named `banking_transfer_db` exists.
2. Start Eureka Server and Account Service first.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open:
   - Swagger UI: http://localhost:9004/api/swagger-ui.html
   - Health: http://localhost:9004/api/actuator/health
