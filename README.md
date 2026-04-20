# Leasing Management System (CS489 Final Exam)

## Project Overview

This project is a CS489 Final Exam backend application.
It provides an Apartment Leasing Management REST API built with Spring Boot, JPA, and PostgreSQL.

## Tech Stack

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- PostgreSQL
- Springdoc OpenAPI (Swagger UI)

## Project Structure

```text
src/main/java/com/aspd/finalexam/leasing_management_system
├── config
│   └── OpenApiConfig.java
├── controller
│   ├── ApartmentController.java
│   ├── LeaseController.java
│   └── RevenueController.java
├── dto
│   ├── AddressDto.java
│   ├── ApartmentResponseDto.java
│   ├── ApartmentSummaryDto.java
│   ├── LeaseCreateRequestDto.java
│   ├── LeaseResponseDto.java
│   ├── RevenueResponseDto.java
│   └── TenantSummaryDto.java
├── model
│   ├── Address.java
│   ├── Apartment.java
│   ├── Lease.java
│   └── Tenant.java
├── repository
│   ├── AddressRepository.java
│   ├── ApartmentRepository.java
│   ├── LeaseRepository.java
│   └── TenantRepository.java
├── service
│   ├── ApartmentService.java
│   ├── LeaseService.java
│   └── RevenueService.java
└── LeasingManagementSystemApplication.java
```

## Database Setup (PostgreSQL)

- Create database: `leasing_db`
- Update credentials in `src/main/resources/application.properties` if needed:
  - `spring.datasource.url=jdbc:postgresql://localhost:5432/leasing_db`
  - `spring.datasource.username=postgres`
  - `spring.datasource.password=postgres`
- The app uses:
  - `spring.jpa.hibernate.ddl-auto=create`
  - `src/main/resources/data.sql` to load exam sample data

## Run the Application

```bash
./mvnw spring-boot:run
```

Or:

```bash
./mvnw clean package
java -jar target/leasing-management-system-0.0.1-SNAPSHOT.jar
```

## Swagger / OpenAPI

- Swagger UI: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
- OpenAPI JSON: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

## Precise Exam Workflow

- Start PostgreSQL and ensure `leasing_db` exists.
- Verify datasource settings in `src/main/resources/application.properties`.
- Run the app with `./mvnw spring-boot:run`.
- Open Swagger UI at [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html).
- Execute required endpoints:
  - `GET /api/apartments?state=IL`
  - `GET /api/leases`
  - `GET /api/revenue?state=IL`
  - `POST /api/leases/apartments/1/tenants/2`
- Use this POST body:

```json
{
  "leaseNumber": "PJ692-74582",
  "startDate": "2026-04-20",
  "endDate": "2026-04-20",
  "monthlyRentalRate": 1255.00
}
```

- Capture required evidence and place all images in `screenshots/`.
- Zip the full project folder for submission.

## Required API Endpoints

### 1) Apartments by State
- `GET /api/apartments?state=IL`
- Sorted by `propertyName` (ASC), then `size` (ASC), including full address.

### 2) All Leases
- `GET /api/leases`
- Sorted by `leaseNumber` (ASC), including apartment and tenant data.

### 3) Revenue by State
- `GET /api/revenue?state=IL`
- Returns projected total revenue for leases in the given state.

### 4) Create Lease
- `POST /api/leases/apartments/{apartmentId}/tenants/{tenantId}`

```json
{
  "leaseNumber": "PJ692-74582",
  "startDate": "2026-04-20",
  "endDate": "2026-04-20",
  "monthlyRentalRate": 1255.00
}
```

## Sample Data Loaded

- Addresses: 3
- Apartments: 3
- Tenants: 2
- Leases: 4

Data is loaded from `src/main/resources/data.sql`.

## Screenshots

All required screenshots are included in the `screenshots/` folder:

- Domain model
- Apartments by state
- All leases
- Revenue
- Create lease
- Database tables
- Swagger

## Submission Notes

- Keep all evidence images in `screenshots/` (PNG/JPG).
- Include the UML/domain model image in `screenshots/`.
- Submit the zipped full project folder.
