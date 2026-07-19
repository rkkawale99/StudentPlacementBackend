# 🎓 Student Placement Management System - Backend

A secure and scalable **Spring Boot REST API** for the **Student Placement Management System**. This backend manages Students, Companies, Administrators, Job Drives, Applications, Interviews, Placement Results, Notifications, and Departments with **JWT Authentication** and **Role-Based Authorization**.

---

# 🚀 Features

## 🔐 Authentication & Authorization
- JWT Authentication
- Role-Based Access Control (ADMIN, COMPANY, STUDENT)
- BCrypt Password Encryption
- Secure REST APIs

---

## 👨‍🎓 Student Module
- Student Registration & Login
- Student Dashboard
- Student Profile Management
- Academic Details
- Resume & Photo Upload
- Skills Management
- Apply for Jobs
- Track Applications
- Interview Schedule
- Placement Status

---

## 🏢 Company Module
- Company Registration
- Company Dashboard
- Company Profile
- Logo Upload
- Create & Manage Job Drives
- View Applicants
- Schedule Interviews
- Upload Offer Letters

---

## 👨‍💼 Admin Module
- Admin Registration
- Student Approval
- Department Management
- Monitor Placement Activities

---

## 💼 Job Management
- Create Job Drives
- Update Job Details
- Change Job Status
- Delete Jobs
- Student Job Recommendations

---

## 📄 Application Management
- Apply for Jobs
- View Applications
- Company-wise Applications
- Job-wise Applications
- Candidate Ranking
- Update Application Status

---

## 📅 Interview Management
- Schedule Interviews
- Company Interview Dashboard
- Student Interview Dashboard
- Update Interview Status

---

## 🏆 Placement Result
- Generate Offer Letters
- Select / Reject Candidates
- Placement Dashboard

---

## 📢 Announcement Module
- Create Announcements
- Update Announcements
- Delete Announcements
- View Announcements

---

## 🔔 Notification Module
- Send Notifications
- Read Notifications
- Notification History

---

# 🛠️ Technology Stack

- Java 21
- Spring Boot
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok
- ModelMapper

---

# 📂 Project Structure

```
src
└── main
    ├── java
    │   └── com.rkktechnology.placements
    │       ├── Config
    │       ├── Controllers
    │       ├── Entity
    │       ├── Exceptions
    │       ├── Mapper
    │       ├── Repository
    │       ├── ResObj
    │       ├── Response
    │       ├── Security
    │       ├── Services
    │       │   └── ServiceImp
    │       └── PlacementsApplication.java
    │
    └── resources
        ├── application.properties
        └── static
```

---

# ⚙️ Prerequisites

- Java 21+
- Maven 3.9+
- PostgreSQL 15+
- VS Code / IntelliJ IDEA / Eclipse

---

# 🗄️ Database Configuration

Update **application.properties**

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/placements
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

# ▶️ Running the Project

Clone repository

```bash
git clone https://github.com/rkkawale99/StudentPlacementBackend.git
```

Go inside project

```bash
cd StudentPlacementBackend
```

Install dependencies

```bash
mvn clean install
```

Run project

```bash
mvn spring-boot:run
```

Server starts at

```
http://localhost:8080
```

---

# 🔐 Authentication

The API uses JWT Bearer Token authentication.

Example Header

```
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJSdXNoaTIzQGdtYWlsLmNvbSIsImlhdCI6MTc4NDM4NDUwMSwiZXhwIjoxNzg0NDcwOTAxfQ.skFg4wh39czibQsj7vnOEys4I2eBieauDesMSCF2dG4
```

---

# 📡 REST API Modules

## Authentication

```
POST   /api/auth/login
POST   /api/auth/register/student
POST   /api/auth/register/company
POST   /api/auth/register/admin
```

---

## Students

```
GET    /api/students
GET    /api/students/{id}
GET    /api/students/dashboard
GET    /api/students/get
GET    /api/students/get/photo
POST   /api/students/create
POST   /api/students/upload
DELETE /api/students/{id}
```

---

## Companies

```
GET    /api/companies
GET    /api/companies/get
GET    /api/companies/dashboard
GET    /api/companies/get/photo
POST   /api/companies/update
POST   /api/companies/upload
DELETE /api/companies/{id}
```

---

## Jobs

```
GET    /api/jobs
GET    /api/jobs/{id}
GET    /api/jobs/company
GET    /api/jobs/student/{studentId}
POST   /api/jobs
PUT    /api/jobs/{id}
PUT    /api/jobs/{jobId}/status
DELETE /api/jobs/{id}
```

---

## Applications

```
POST   /api/applications/apply
GET    /api/applications/student/{studentId}
GET    /api/applications/company
GET    /api/applications/job/{jobId}
GET    /api/applications/job/sorted/{jobId}
PUT    /api/applications/{applicationId}/status
```

---

## Interviews

```
POST   /api/interviews
PUT    /api/interviews/{id}
PUT    /api/interviews/{interviewId}/status
GET    /api/interviews/company
GET    /api/interviews/student/{studentId}
```

---

## Placement Results

```
GET    /api/placement-results
GET    /api/placement-results/{applicationId}
POST   /api/placement-results
POST   /api/placement-results/company/offer/send
PUT    /api/placement-results/{id}
DELETE /api/placement-results/{id}
```

---

## Departments

```
GET    /api/departments
GET    /api/departments/{id}
POST   /api/departments/create
PUT    /api/departments/{id}
DELETE /api/departments/{id}
```

---

## Skills

```
GET    /api/skills
GET    /api/skills/{id}
POST   /api/skills/create
PUT    /api/skills/{id}
DELETE /api/skills/{id}
```

---

## Student Skills

```
POST   /api/student-skills/assign
DELETE /api/student-skills/remove/{skillId}
GET    /api/student-skills/student/{studentId}
```

---

## Notifications

```
POST   /api/notifications
GET    /api/notifications/user/{userId}
PUT    /api/notifications/{notificationId}/read
```

---

## Announcements

```
GET    /api/announcements
GET    /api/announcements/{id}
POST   /api/announcements
PUT    /api/announcements/{id}
DELETE /api/announcements/{id}
```

---

## Admin

```
POST   /api/admins
PUT    /api/admins/approve-student/{studentId}
```

---

# 🔒 Security Features

- JWT Authentication
- Spring Security
- Role-Based Authorization
- BCrypt Password Encoding
- Protected REST APIs

---

# 🚀 Future Enhancements

- Email Notifications
- Resume Parser
- Skill Recommendation Engine
- Analytics Dashboard
- Real-Time Notifications (WebSocket)
- Interview Feedback System

---

# 👨‍💻 Developer

**Rushikesh Kawale**

Java Full Stack Developer

GitHub: https://github.com/rkkawale99

---

# 📜 License

This project is developed for educational and learning purposes as a complete **Campus Placement Management System** using **Spring Boot**, **React**, and **PostgreSQL**.