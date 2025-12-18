# Access API

A RESTful API for managing access control in residential condominiums, built with Spring Boot following Hexagonal Architecture (Ports and Adapters) principles.

## 📋 Table of Contents

- [About](#about)
- [Features](#features)
- [Architecture](#architecture)
- [Technologies](#technologies)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running the Application](#running-the-application)
- [API Endpoints](#api-endpoints)
- [Database](#database)
- [Project Structure](#project-structure)
- [Contributing](#contributing)

## 📖 About

Access API is a system designed to manage and control access to residential condominiums. It allows registering residents, visitors, and users (administrators), as well as tracking visits.

**This project is being developed for educational purposes as I'm deepening my knowledge in Hexagonal Architecture (Ports and Adapters pattern).** The main goal is to practice and understand how to implement clean architecture principles, ensuring separation of concerns, maintainability, and testability.

## ✨ Features

- **User Management**: Create and manage system users with admin privileges
- **Resident Management**: Register residents with their personal information (CPF, address, phone)
- **Visitor Management**: Register and track visitors by RG (ID document)
- **Visit Tracking**: Record visits between visitors and residents
- **Business Validation**: Prevents duplicate registrations and enforces business rules
- **In-Memory Database**: Uses H2 database for easy development and testing

## 🏗️ Architecture

The project follows **Hexagonal Architecture** (Ports and Adapters), organized in three main layers:

### Core Layer (Domain)
- **Domain Models**: Pure Java objects representing business entities (User, Resident, Visitor, Visit, People)
- **Ports**: Interfaces defining contracts for services and repositories
- **Services**: Business logic implementation

### Adapter Layer
- **Controllers**: REST API endpoints
- **DTOs**: Data Transfer Objects for API communication
- **Converters**: Transform between DTOs and Domain objects
- **Entities**: JPA entities for database persistence
- **Repository Adapters**: Implementation of repository ports

### Infrastructure Layer
- **Configuration**: Spring beans and application setup
- **Exception Handlers**: Global error handling

## 🚀 Technologies

- **Java 17**
- **Spring Boot 4.0.0**
    - Spring Web MVC
    - Spring Data JPA
    - H2 Console
- **H2 Database** (in-memory)
- **Lombok** - Reduces boilerplate code
- **ModelMapper 3.2.6** - Object mapping
- **Maven** - Dependency management

## 📦 Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use the included Maven Wrapper)

## 🔧 Installation

1. Clone the repository:
```bash
git clone https://github.com/Patrickbpds/access-api.git
cd access-api
```

2. Build the project:
```bash
./mvnw clean install
```

Or on Windows:
```bash
mvnw.cmd clean install
```

## ▶️ Running the Application

Run the application using Maven:

```bash
./mvnw spring-boot:run
```

Or on Windows:
```bash
mvnw.cmd spring-boot:run
```

The application will start on `http://localhost:8080`

## 📡 API Endpoints

### Users

- **POST** `/users` - Create a new user
  ```json
  {
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "admin": true
  }
  ```

### Residents

- **POST** `/residents` - Create a new resident
  ```json
  {
    "name": "Jane Smith",
    "cpf": "12345678900",
    "address": "123 Main St, Apt 4B",
    "phone": "+1234567890"
  }
  ```

- **GET** `/residents` - List all residents

### Visitors

- **POST** `/visitors` - Create a new visitor
  ```json
  {
    "name": "Mike Johnson",
    "rg": "123456789"
  }
  ```

- **GET** `/visitors` - List all visitors
- **GET** `/visitors/{rg}` - Get visitor by RG

## 🗄️ Database

The application uses **H2** in-memory database. You can access the H2 Console at:

**URL**: `http://localhost:8080/h2-console`

**Connection Details**:
- JDBC URL: `jdbc:h2:mem:accessdb`
- Username: `admin`
- Password: `admin`

## 📁 Project Structure

```
access-api/
├── src/main/java/com/patrick/accessapi/
│   ├── adapter/
│   │   ├── controllers/      # REST Controllers
│   │   ├── converters/       # DTO ↔ Domain converters
│   │   ├── dtos/            # Data Transfer Objects
│   │   ├── entities/        # JPA Entities
│   │   └── repositories/    # Repository implementations
│   ├── core/
│   │   ├── domain/          # Domain models
│   │   ├── exceptions/      # Business exceptions
│   │   ├── ports/           # Port interfaces
│   │   └── services/        # Business logic
│   └── infra/
│       ├── handlers/        # Exception handlers
│       └── BeansConfig.java # Spring configuration
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## 🔍 Business Rules

- **Users**: Email must be unique
- **Residents**: CPF must be unique
- **Visitors**: RG must be unique
- All entities are associated with a `People` object containing basic personal information

## 🤝 Contributing

1. Fork the project
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 Notes

- The application runs with an in-memory H2 database, so all data is lost when the application stops
- SQL queries are logged in the console (see `application.properties`)
- The project uses Lombok annotations to reduce boilerplate code

## 📄 License

This project is available for educational and development purposes.

---

**Author**: 
 - **LinkedIn**: [Patrick Batista](https://www.linkedin.com/in/patrick-development/)
 - **GitHub**: [@Patrickbpds](https://github.com/Patrickbpds)

**Purpose**: Learning and practicing Hexagonal Architecture principles