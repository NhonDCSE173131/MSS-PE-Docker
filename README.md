# MSS301 Spring Boot Microservices - BlindBox Management System

## Project Overview
This is a microservices-based application for managing BlindBox products, built with Spring Boot and deployed using Docker.

## Architecture
- **API Gateway** (Port 8080): Single entry point routing to microservices
- **MSAccount** (Port 8081): Account management and authentication
- **MSBrand** (Port 8082): Brand management
- **MSBlindBox** (Port 8083): BlindBox product management
- **Frontend** (Port 80): Web interface for testing APIs

## Technology Stack
- Spring Boot 3.3.4
- Java 17
- MS SQL Server
- JWT Authentication
- Docker & Docker Compose
- OpenFeign for inter-service communication

## Databases
- MSS301Summer25DBAccount (MSAccount service)
- MSS301Summer25DBBrand (MSBrand service)
- MSS301Summer25DBBlindBox (MSBlindBox service)

## Quick Start

### Prerequisites
- Docker Desktop installed
- Docker Compose installed

### Running the Application
```bash
docker-compose up --build
```

### Accessing the Application
- Frontend: http://localhost
- API Gateway: http://localhost:8080
- MSAccount: http://localhost:8081
- MSBrand: http://localhost:8082
- MSBlindBox: http://localhost:8083

## API Endpoints

### Authentication
- POST `/api/auth/login` - Login with email/password

### BlindBoxes
- GET `/api/blindboxes` - List all blind boxes (No auth required)
- POST `/api/blindboxes` - Create new blind box (Admin only)
- PUT `/api/blindboxes/{id}` - Update blind box (Admin only)
- DELETE `/api/blindboxes/{id}` - Delete blind box (Admin only)

## Test Accounts
| Email | Password | Role | Status |
|-------|----------|------|--------|
| admin@blindboxes.vn | @2 | Administrator | Active |
| john@blindboxes.vn | @2 | Member | Active |
| michel@blindboxes.vn | @2 | Moderator | Active |
| dev@blindboxes.vn | @2 | Developer | Active |

## Project Structure
```
PE_MSS/
├── APIGateway_StudentCode/    # API Gateway service
├── MSAccount_StudentCode/      # Account management service
├── MSBrand_StudentCode/        # Brand management service
├── MSBlindBox_StudentCode/     # BlindBox management service
├── frontend/                   # Web UI for testing
└── docker-compose.yml         # Docker orchestration
```

## Development Notes
- Each microservice has its own database (Database per Service pattern)
- JWT tokens are required for protected endpoints
- All services communicate through the API Gateway
- Entity classes are mirrored across services where needed

## Author
Student Code: MSS301_SU25_TrialTest

