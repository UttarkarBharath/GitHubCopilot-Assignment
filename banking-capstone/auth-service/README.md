# Auth Service

## Overview
This service manages user registration, login, JWT-based authentication, and role-based authorization for the banking platform.

## Features
- User registration
- User login
- JWT token generation and validation
- Role-based authorization
- Eureka registration
- Swagger documentation

## Run Locally
1. Make sure PostgreSQL is running and a database named `banking_auth_db` exists.
2. Start Eureka Server first.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. Open:
   - Swagger UI: http://localhost:9001/api/swagger-ui.html
   - Health: http://localhost:9001/api/actuator/health
