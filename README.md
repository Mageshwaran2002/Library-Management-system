# Library_Management_System

A Spring Boot 3.5.4 based Library Management System built with Java 21 and PostgreSQL 17.6, providing full CRUD operations for managing Books, Authors, Members, and Borrowings. This project demonstrates best practices in Spring Boot REST APIs, Spring Data JPA, custom queries, and API documentation with Swagger UI.

## 🚀 Features: 
- CRUD Operations Manage Books, Authors, Members, and Borrowings.

- Swagger UI Integration Interactive API documentation and testing.

- PostgreSQL Integration Relational database with schema designed for library management.

- RESTful API Design Clean separation of Controller, Service, and Repository layers.

## 🛠️ Tech Stack: 
- Java: 21 
- Spring Boot: 3.5.4 
- PostgreSQL: 17.6 
- Spring Data JPA 
- Swagger (springdoc-openapi) 
- IDE: IntelliJ IDEA

### Running the Application 

Clone the repository: git clone https://github.com/your-username/library-management-system.git 

cd library-management-system

Open the project in IntelliJ IDEA (or any IDE).

#### Run the application: 
./mvnw spring-boot:run

#### Access Swagger UI at: 
http://localhost:8080/swagger-ui/index.html

## API Endpoints: 
#### Book APIs 

POST /books → Add a new book 

GET /books → Get all books 

GET /books/{id} → Get book by ID 

PUT /books/{id} → Update a book 

DELETE /books/{id} → Delete a book

#### Author APIs 
Similar CRUD endpoints for Authors

#### Member APIs 
Similar CRUD endpoints for Members

#### Borrowing APIs 
Similar CRUD endpoints for Borrowings

## Project Structure: 
src/main/java/com/example/library 

│── controller/ # REST Controllers 

│── service/ # Business logic 

│── repository/ # Spring Data JPA Repositories 

│── entity/ # JPA Entities (Book, Author, Member, Borrowing) 

│── dto/ # Data Transfer Objects (optional) 

│── exception/ # Custom exceptions (e.g., BookNotFoundException)

## Future Enhancements: 
- JWT authentication & role-based access. 

- Docker support for containerized deployment. 

- Unit & Integration testing with JUnit and Mockito.

# Author 
Rohith H MCA (2023–2025)

Backend Developer (Java + Spring Boot + PostgreSQL)

## 💼 LinkedIn : 
www.linkedin.com/in/rohith-h-723145295 
## 🖥️ GitHub : 
https://github.com/Rohith-Parambath


💼 LinkedIn : www.linkedin.com/in/rohith-h-723145295
🖥️ GitHub : https://github.com/Rohith-Parambath
