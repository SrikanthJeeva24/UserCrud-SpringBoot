User CRUD API

Production-style CRUD REST API built using Spring Boot, MySQL, DTO architecture, and layered backend design.

Tech Stack
Java 21
Spring Boot
Spring Data JPA
Hibernate
MySQL
Maven
Lombok
Postman
Features
Create User
Get All Users
Get User By ID
Update User
Delete User
DTO-based architecture
Layered architecture
ResponseEntity usage
Constructor Injection
MySQL integration
Project Structure
com.springboot.usercrud
│
├── controller
├── service
├── repository
├── entity
├── dto
└── UsercrudApplication
API Endpoints
Method	Endpoint	Description
POST	/users	Create user
GET	/users	Get all users
GET	/users/{id}	Get user by ID
PUT	/users/{id}	Update user
DELETE	/users/{id}	Delete user
Sample Request
Create User
Endpoint
POST /users
Request Body
{
  "name": "Srikanth",
  "email": "srikanth@gmail.com"
}
Response
{
  "id": 1,
  "name": "Srikanth",
  "email": "srikanth@gmail.com"
}
Database Configuration
application.properties
spring.application.name=usercrud


spring.datasource.url=jdbc:mysql://localhost:3306/usercrud
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD


spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Run Project
Clone Repository
git clone https://github.com/your-username/usercrud.git
Open Project

Import as:

Existing Maven Project

inside Eclipse or IntelliJ IDEA.

Run Application

Run:

UsercrudApplication.java

Application runs on:

http://localhost:8080
Postman Testing

Use Postman to test REST APIs.

Example:

GET http://localhost:8080/users
Future Improvements
Validation
Global Exception Handling
Swagger Documentation
JWT Authentication
Pagination
Docker Support
Logging
Deployment
Author

Srikanth Jeeva

LinkedIn: https://www.linkedin.com/in/srikanth-jeeva/
GitHub: https://github.com/SrikanthJeeva24