# Sequence Flows

## 1. Customer Onboarding Flow
1. Client submits customer onboarding request to API Gateway
2. Gateway forwards the request to Customer Service
3. Customer Service validates customer details
4. Customer Service creates customer profile and KYC status
5. Customer Service responds with created customer data

## 2. Account Opening Flow
1. Client requests account creation
2. Gateway routes to Account Service
3. Account Service validates customer existence through Customer Service
4. Account Service creates account and initial balance
5. Response is returned to the client

## 3. Fund Transfer Flow
1. Client submits transfer request
2. Gateway forwards request to Transfer Service
3. Transfer Service validates account details
4. Transfer Service checks fraud rules
5. Transfer Service updates ledger state
6. Transfer Service returns transfer result

## 4. Authentication Flow
1. Client calls Auth Service with login credentials
2. Auth Service validates credentials
3. Auth Service generates JWT
4. JWT is returned to the client
5. Client uses JWT in subsequent secure requests
