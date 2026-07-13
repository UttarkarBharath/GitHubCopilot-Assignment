# Banking Eureka Server

## Overview
This module provides a Spring Cloud Netflix Eureka discovery server for the banking microservices platform.

## Features
- Service registration
- Service discovery
- Health monitoring via Spring Boot Actuator

## Run Locally
1. Open a terminal in this directory.
2. Run:
   ```bash
   mvn spring-boot:run
   ```
3. Open the dashboard at:
   - http://localhost:8761
   - Health endpoint: http://localhost:8761/actuator/health

## Default Configuration
- Port: 8761
- Eureka dashboard: enabled
- Self-registration: disabled
