# Account Service

## Overview
This service manages bank account opening, closing, deposits, withdrawals, and balance checks.

## Features
- Open account
- Close account
- Deposit money
- Withdraw money
- Check balance
- Transactional balance updates
- Eureka registration
- Swagger documentation

## Run Locally
1. Make sure PostgreSQL is running and a database named `banking_account_db` exists.
2. Start Eureka Server first.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open:
   - Swagger UI: http://localhost:9003/api/swagger-ui.html
   - Health: http://localhost:9003/api/actuator/health
