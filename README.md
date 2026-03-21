# BM CAP Workout

A CAP Java application based on SAP's cloud-cap-samples-java.

## Overview

This project demonstrates how to build business applications using the [CAP Java SDK](https://cap.cloud.sap).

## Prerequisites

- Java 21 (recommend [SapMachine 21](https://sap.github.io/SapMachine/))
- Apache Maven
- Node.js (for CDS tooling)

## Getting Started

### Build and Run

```bash
mvn spring-boot:run
```

### Access the Application

- http://localhost:8080 - Index page
- http://localhost:8080/fiori.html - Application UI
- http://localhost:8080/swagger/index.html - Swagger UI for CatalogService API

### Test Users (Local Development)

- User: `user`, password: `user` - to browse
- User: `admin`, password: `admin` - to manage

## Project Structure

- `db/` - Database models and data
- `srv/` - Service definitions and handlers
- `app/` - UI applications
- `integration-tests/` - Integration tests
- `mtx/` - Multitenancy support

## License

Apache-2.0