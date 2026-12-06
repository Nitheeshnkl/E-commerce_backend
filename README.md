# E-commerce Backend

Backend REST API for an e-commerce platform built with **Spring Boot**, **Java**, and **SQL**, starting from the [`spring-api-starter`](https://github.com/mosh-hamedani/spring-api-starter) foundation and extended with store controllers, DTOs, entities, mappers, and repositories.

## Key Modules & Structure

Based on the current project layout (`src/main`):

- **Controllers (`controllers/`)**: Request handling and API endpoints (`HomeController`, `MessageController`, `ProductController`, `UserController`).
- **DTOs (`dtos/`)**: Request/response payloads for users, products, and password updates (`UserDto`, `RegisterUserRequest`, `UpdateUserRequest`, `ChangePasswordRequest`, `ProductDto`).
- **Entities (`entities/`)**: Domain persistence models (`Message`, plus store/practice entities under `practiceEntities/`).
- **Mappers (`mappers/`)**: Conversions between entities and DTOs (`ProductMapper`, `UserMapper`).
- **Repositories (`repositories/`)**: Data access layer (`TeacherRepository`, plus store data access).
- **Resources & Database (`src/main/resources/`)**: Static/template files and `script.sql` for database schema/setup.

## Getting Started

### Prerequisites
- **Java** (JDK compatible with the project's `pom.xml`)
- **Maven** (or use the included Maven wrapper `./mvnw`)
- **Database** configured for your Spring Boot profile and `script.sql`

### Run Locally

1. Clone the repository:
   ```bash
   git clone [https://github.com/Nitheeshnkl/E-commerce_backend.git](https://github.com/Nitheeshnkl/E-commerce_backend.git)
   cd E-commerce_backend
