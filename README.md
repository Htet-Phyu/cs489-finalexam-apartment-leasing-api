# Leasing Management System (CS489 Final Exam)

Spring Boot + JPA + PostgreSQL backend for the CS489 final exam apartment leasing problem.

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
├── controller
├── dto
├── model
├── repository
├── service
└── LeasingManagementSystemApplication.java
```

## Database Setup (PostgreSQL)

1. Create database:
   - `leasing_db`
2. Update credentials in `src/main/resources/application.properties` if needed:
   - `spring.datasource.url=jdbc:postgresql://localhost:5432/leasing_db`
   - `spring.datasource.username=postgres`
   - `spring.datasource.password=postgres`
3. App uses:
   - `spring.jpa.hibernate.ddl-auto=create`
   - `src/main/resources/data.sql` for loading the required sample exam data.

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

- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- OpenAPI JSON: [http://localhost:8080/api-docs](http://localhost:8080/api-docs)

## Required API Endpoints

1. Get apartments for a given state (sorted by propertyName ASC, then size ASC, with full address):
   - `GET /api/apartments?state=IL`

2. Get all leases (sorted by leaseNumber ASC, includes apartment + tenant data):
   - `GET /api/leases`

3. Get projected total revenue by state:
   - `GET /api/revenue?state=IL`

4. Add/register a new lease for a given apartmentId and tenantId:
   - `POST /api/leases/apartments/{apartmentId}/tenants/{tenantId}`
   - Example body:

```json
{
  "leaseNumber": "PJ692-74582",
  "startDate": "2026-04-20",
  "endDate": "2027-04-19",
  "monthlyRentalRate": 1255.00
}
```

## Sample Data Loaded

- Addresses: 3
- Apartments: 3
- Tenants: 2
- Leases: 4

Data is loaded from `data.sql` to match the exam-provided dataset.

## Submission Notes (Manual Work Required)

Keep a folder named `screenshots` at project root (already present in this project).  
Add your required evidential screenshots (PNG/JPG), including:

- Apartments-by-state API result
- All leases API result
- Revenue-by-state API result
- POST add new lease API result
- Database table screenshot(s)
- Swagger/OpenAPI page screenshot

Also add your UML domain model image file to the project (recommended location: `screenshots`).

When done, zip the entire project folder (including `screenshots`) for submission.
