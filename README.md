📚 Teacher Management CRUD Application

A simple Spring Boot REST API for managing teachers.
This project demonstrates CRUD operations using Spring Boot, Spring Data JPA, and H2 Database.

🚀 Features

Add a new teacher

Fetch all teachers

Update teacher details

Delete a teacher

Uses in-memory H2 database

RESTful APIs

Beginner-friendly project structure

🛠️ Tech Stack

Java: 17

Spring Boot: 4.0.1

Spring Data JPA

H2 Database

Maven

Apache Tomcat (Embedded)

📂 Project Structure
teachercrud
│
├── controller
│   └── TeacherController.java
│
├── model
│   └── Teacher.java
│
├── repository
│   └── TeacherRepository.java
│
├── TeachercrudApplication.java
│
├── application.properties
└── pom.xml

📌 API Endpoints
Method	Endpoint	Description
POST	/teachers	Add a new teacher
GET	/teachers	Get all teachers
PUT	/teachers/{id}	Update teacher
DELETE	/teachers/{id}	Delete teacher
