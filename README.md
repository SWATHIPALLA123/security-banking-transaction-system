# Secure Banking Transaction System

A Spring Boot REST API project for secure banking transactions with authentication, account management, money transfer, audit logging, Swagger documentation, and MySQL database integration.

---

# Features

- User Registration & Login
- JWT Authentication
- Create Bank Account
- Get Account Details
- Money Transfer Between Accounts
- Transaction History
- Audit Logging
- Global Exception Handling
- Swagger API Documentation
- MySQL Database Integration
- Layered Architecture

---

# Technologies Used

- Java 17
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Swagger OpenAPI
- Lombok

---

# Project Structure

```plaintext
src/main/java/com/banking/system

├── audit
├── config
├── controller
├── dto
├── entity
├── exception
├── repository
├── security
├── service
├── util
├── validation
```

---

# API Endpoints

## Authentication APIs

### Register User

```http
POST /api/auth/register
```

### Login User

```http
POST /api/auth/login
```

---

## Account APIs

### Create Account

```http
POST /api/accounts
```

### Get Account

```http
GET /api/accounts/{id}
```

---

## Transaction APIs

### Transfer Money

```http
POST /api/transactions/transfer
```

Request Body:

```json
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 1000
}
```

---

# MySQL Configuration

## application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/banking_system
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

---

# MySQL Database

## Create Database

```sql
CREATE DATABASE banking_system;
```

---

# Run Project

## Clone Repository

```bash
git clone https://github.com/SWATHIPALLA123/security-banking-transaction-system.git
```

## Open Project

Import project into Eclipse IDE.

---

## Run Application

Run:

```plaintext
SecureBankingTransactionSystemApplication.java
```

---

# Swagger URL

```plaintext
http://localhost:8080/swagger-ui/index.html
```

---

# Postman Testing

## Register User

```json
{
  "username": "swathi",
  "password": "12345"
}
```

---

## Create Account

```json
{
  "accountHolderName": "Ravi",
  "accountType": "SAVINGS",
  "balance": 5000
}
```

---

## Transfer Money

```json
{
  "fromAccountId": 1,
  "toAccountId": 2,
  "amount": 1000
}
```

---

# GitHub Repository

```plaintext
https://github.com/SWATHIPALLA123/security-banking-transaction-system
```

---

# Author

## Swathi Palla

GitHub:

```plaintext
https://github.com/SWATHIPALLA123
```
