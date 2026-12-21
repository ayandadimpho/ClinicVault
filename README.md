# ClinicVault

### Patient Information Management System

ClinicVault is a Java-based patient information management system designed to help healthcare professionals organise and manage patient records.

The project is being developed as a practical learning project to strengthen my skills in Java, Spring Boot, relational databases and backend development.

## Technologies

- **Java 21** – Primary programming language
- **Spring Boot** – Backend application framework
- **Spring Data JPA** – Database persistence
- **PostgreSQL** – Relational database
- **Maven** – Dependency and build management
- **JUnit** – Testing

## Current Progress

The initial project structure and patient entity have been created.

Implemented so far:
- Patient entity mapped to a database table.
- Automatically generated patient database ID.
- Unique constraint on the patient's national ID.
- Required fields for national ID and date of birth.
- PostgreSQL database configuration.

## Planned Features

- Register new patients.
- Prevent duplicate patient registrations.
- Search for patients using their national ID or file number.
- Store multiple consultations for each patient.
- Manage patient records according to user roles and permissions.
- Archive inactive patient records instead of deleting them.

## Project Status

**Currently under development.**

This project is being built incrementally, with a focus on clean code, database integrity, testing and understanding backend development concepts.

## Important Note

ClinicVault is an educational development project and is not currently intended for use with real patient information.
