# Job Application Tracker REST API

A REST API for managing and tracking job applications with detailed application status tracking.

## Features

- Full CRUD operations for job applications
- Track application status (applied, rejected, interview, offered)
- Filter applications by company and status
- Manage job details and company information
- In-memory data storage with HashMap
- Clean architecture (Entity, Repository, Service, Controller)
- RESTful API design

## Tech Stack

Java | Spring Boot | REST API | HashMap (in-memory storage)

## Getting Started

```bash
git clone https://github.com/JohnImorin/JobApplicationTrackerAPI.git
cd JobApplicationTrackerAPI
```

Run:
```bash
mvn spring-boot:run
```

API runs on `http://localhost:8080`

## API Endpoints

- `GET /api/applications` - Get all applications
- `GET /api/applications/{id}` - Get application by ID
- `POST /api/applications` - Create new application
- `PUT /api/applications/{id}` - Update application status
- `DELETE /api/applications/{id}` - Delete application
- `GET /api/applications/status/{status}` - Filter by status
- `GET /api/applications/company/{company}` - Filter by company

## Author

John Fabrice Imorin | CS Graduate | Junior Backend Developer  
📧 johnsteiner900@gmail.com | 🔗 [LinkedIn](https://linkedin.com/in/john-fabrice-imorin-526a4722b)
