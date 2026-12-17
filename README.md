# Smart Campus Placement & Job Matching System

A Java and Spring Boot REST API that helps a college manage student profiles, company details, job openings, eligibility checks, and job applications.

## Features

- Register and view student profiles with department, CGPA, skills, and resume URL
- Register and view recruiting companies
- Companies can post jobs with required skills, minimum CGPA, location, and deadline
- Find jobs matching a student's CGPA and skills
- Students can apply for jobs
- Prevent duplicate applications and applications after the deadline
- Track application status: APPLIED, UNDER_REVIEW, SHORTLISTED, REJECTED, SELECTED
- Validation and centralized API error responses

## Tech stack

- Java 17
- Spring Boot 3.5.5
- Spring Web / REST API
- Spring Data JPA and Hibernate
- MySQL
- Maven
- Jakarta Bean Validation

## Requirements

Install JDK 17+, MySQL Server, and Maven. You can use IntelliJ IDEA or VS Code to open and run the project.

## Database configuration

Create a database:

```sql
CREATE DATABASE campus_placement_db;
```

The application uses environment variables for database configuration. Defaults are in `src/main/resources/application.properties`:

- `DB_URL`: `jdbc:mysql://localhost:3306/campus_placement_db?createDatabaseIfNotExist=true`
- `DB_USERNAME`: `root`
- `DB_PASSWORD`: `change_me`

Change the local password or set environment variables before running. Never publish your real database password.

## Run

From the project folder:

```bash
mvn spring-boot:run
```

API base URL: `http://localhost:8080`

## API guide

### Students

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/students` | List students |
| GET | `/api/students/{id}` | Get one student |
| POST | `/api/students` | Register a student |
| GET | `/api/students/{id}/eligible-jobs` | Find jobs matching CGPA and skills |
| GET | `/api/students/{id}/applications` | View a student's applications |

Example `POST /api/students`:

```json
{
  "fullName": "Ananya Rao",
  "email": "ananya@example.com",
  "department": "Computer Science",
  "cgpa": 8.5,
  "skills": "Java, Spring Boot, MySQL",
  "graduationYear": "2027",
  "resumeUrl": "https://example.com/resume"
}
```

### Companies and jobs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/companies` | List companies |
| POST | `/api/companies` | Register a company |
| POST | `/api/companies/{companyId}/jobs` | Post a job for a company |
| GET | `/api/companies/{companyId}/jobs` | List a company's jobs |
| GET | `/api/jobs` | List all jobs |
| GET | `/api/jobs/{jobId}` | Get one job |

Example `POST /api/companies`:

```json
{
  "companyName": "TechNova",
  "industry": "Software",
  "contactEmail": "careers@technova.example",
  "website": "https://example.com"
}
```

Example `POST /api/companies/1/jobs`:

```json
{
  "jobTitle": "Java Developer Intern",
  "description": "Work with the backend engineering team.",
  "requiredSkills": "Java, Spring Boot, MySQL",
  "minimumCgpa": 7.0,
  "location": "Hyderabad",
  "deadline": "2027-06-30"
}
```

### Applications

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/jobs/{jobId}/apply` | Apply for a job |
| GET | `/api/jobs/{jobId}/applications` | List applications for a job |
| PATCH | `/api/applications/{applicationId}/status` | Update application status |

Example `POST /api/jobs/1/apply`:

```json
{
  "studentId": 1
}
```

Example `PATCH /api/applications/1/status`:

```json
{
  "status": "SHORTLISTED"
}
```

## Suggested manual test flow

1. Create a company with `POST /api/companies`.
2. Create a student with `POST /api/students`.
3. Post a job using the returned company ID.
4. Check matching jobs at `/api/students/{studentId}/eligible-jobs`.
5. Apply at `/api/jobs/{jobId}/apply`.
6. Check applications and update an application status.

Use Postman or another REST client to test the endpoints. This project is a backend API; it does not include a web or mobile frontend or authentication yet.

## GitHub upload

Create a public repository named `smart-campus-placement-system`. Extract this ZIP first, then upload the extracted files and folders (not only the ZIP) to the repository.

If using Git on a computer:

```bash
git init
git add .
git commit -m "Initial commit: Smart Campus Placement System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/smart-campus-placement-system.git
git push -u origin main
```

## Resume description

After running and testing the project, you can use:

**Smart Campus Placement & Job Matching System | Java, Spring Boot, MySQL, Spring Data JPA, REST API**
- Developed REST APIs to manage student profiles, company details, job postings, and applications.
- Implemented job eligibility matching based on student CGPA and required skills.
- Added application tracking, status updates, validation, and duplicate-application prevention.

List only the features you have personally run, tested, and can explain in an interview.
