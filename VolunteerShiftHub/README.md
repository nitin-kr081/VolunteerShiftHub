# Volunteer Shift Hub

## About

Volunteer Shift Hub is a project I'm building using Spring Boot. The main idea is to help organizations manage their profiles and the volunteer opportunities they want to offer.

For now, the project has two main parts:

- **Organizer Profiles:** Organizations can add their details, including their name, email, mission and the causes they work for. They can also update their information and search profiles by cause.
- **Volunteer Shifts:** Organizations can post volunteer opportunities with details such as the title, description and cause tags. Each shift is connected to an organizer profile.

I built this project using a layered structure, with separate controllers, services, repositories, models and DTOs.

## Technologies

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Web
- PostgreSQL
- Maven
- Postman

## Project Structure

```text
src/main/java/edu/sst/volunteershifthub/
│
├── controller/
├── dto/
│   ├── OrganizerProfile/
│   └── VolunteerShift/
│
├── model/
├── repository/
├── service/
│   └── impl/
│
└── resources/
    └── application.properties
```

I have kept the responsibilities separate so that the controllers handle API requests, the services contain the main logic, and the repositories take care of database operations. DTOs are used to handle the data coming into and going out of the API.

## Setting Up the Project

### 1. Database

The project uses PostgreSQL. Before running the application, create a database named `volunteershifthub` and a user named `volunteershift_user`.

You can use these commands in PostgreSQL:

```sql
CREATE USER volunteershift_user WITH PASSWORD 'your_password';

CREATE DATABASE volunteershifthub
OWNER volunteershift_user;
```

Replace `your_password` with your actual database password.

### 2. Environment Variable

I have kept the database password in a `.env` file rather than putting it directly in the application configuration.

Create a `.env` file in the same folder as `pom.xml` and add:

```properties
DB_PASSWORD=your_password
```

Use the same password you created for the PostgreSQL user.

The application reads this value through `application.properties`:

```properties
spring.config.import=file:./.env[.properties]

spring.datasource.url=jdbc:postgresql://localhost:5432/volunteershifthub
spring.datasource.username=volunteershift_user
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

The `.env` file is added to `.gitignore`, so the database password is not pushed to GitHub.

### 3. Running the Application

Once PostgreSQL is running and the database is ready, open the project folder in VS Code.

Open the terminal in the folder containing `pom.xml` and run:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

## API Endpoints

Here are the endpoints currently implemented in the project.

### Organizer Profiles

Base URL: `/api/profiles`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/profiles` | Create a profile |
| GET | `/api/profiles` | Get all profiles |
| GET | `/api/profiles/{id}` | Get a profile by ID |
| PUT | `/api/profiles/{id}` | Replace a profile |
| PATCH | `/api/profiles/{id}` | Update selected fields |
| GET | `/api/profiles/search?tag=environment` | Search by cause |

Example request to create a profile:

```json
{
    "organizationName": "River Cleanup Collective",
    "email": "river-team@example.test",
    "mission": "Organizes riverside cleanups",
    "causes": ["environment"]
}
```

### Volunteer Shifts

Base URL: `/api/listings`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/listings` | Create a shift |
| GET | `/api/listings` | Get all shifts |
| GET | `/api/listings/{id}` | Get a shift by ID |
| PUT | `/api/listings/{id}` | Replace a shift |
| PATCH | `/api/listings/{id}` | Update selected fields |
| GET | `/api/listings/search?tag=cleanup` | Search by cause tag |
| GET | `/api/listings/by-owner/{ownerId}` | Get shifts by organizer |

Example request to create a shift:

```json
{
    "title": "Riverside Sorting Shift",
    "description": "Saturday 09:00 at the east entrance",
    "causeTags": ["cleanup", "environment"],
    "ownerId": 1
}
```

The `ownerId` should refer to an organizer profile that already exists in the database.

## A Few Things About the Implementation

- Each organizer can have multiple volunteer shifts.
- Every volunteer shift is linked to one organizer.
- Organizer causes and shift cause tags are stored as collections.
- DTOs are used instead of directly accepting or returning model objects through the controllers.
- PATCH requests update only the fields included in the request.
- Searches are case-insensitive.
- Duplicate organizer email addresses are not allowed.

The API also handles common error cases:

| Status | When it is returned |
|---|---|
| 200 | Successful read or update |
| 201 | Successful creation |
| 400 | Invalid request data |
| 404 | Profile, shift or organizer not found |
| 409 | Organizer email already exists |

## Testing with Postman

I used Postman to test the API endpoints while developing the project.

The exported collection is included in the repository:

`../postman/Volunteer-Shift-Hub-API.postman_collection.json`

To use it, import the JSON file into Postman and set the collection variable `baseUrl` to:

`http://localhost:8080`

The collection contains requests for both modules, including successful operations and error cases such as invalid input, missing records, duplicate emails and invalid owner IDs.

## Current Scope

At this stage, I've focused on getting the organizer and volunteer shift modules working, including their database relationship, CRUD operations, search functionality and validation.

Features like authentication, pagination, volunteer sign-ups, shift capacity management and cancellations are not included in the current version.