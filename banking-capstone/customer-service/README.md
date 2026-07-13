# Customer Service

## Overview
This service manages customer onboarding, profile updates, customer lookup, deletion, and KYC status updates.

## Features
- Create customer
- Update customer
- View customer
- Delete customer
- KYC management
- Eureka registration
- Swagger documentation

## Run Locally
1. Make sure PostgreSQL is running and a database named `banking_customer_db` exists.
2. Start Eureka Server first.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open:
   - Swagger UI: http://localhost:9002/api/swagger-ui.html
   - Health: http://localhost:9002/api/actuator/health
