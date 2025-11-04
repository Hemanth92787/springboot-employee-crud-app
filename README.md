# Employee Management System - Spring Boot, JPA, and MySQL

A simple Employee Management System built with **Spring Boot**, **Spring Data JPA**, and **MySQL** that performs all basic CRUD operations — Create, Read, Update, and Delete.  
This project demonstrates how to build a RESTful API using Spring Boot with a clean, layered architecture.

---

## 🚀 Features

- Add new employees  
- View all employees  
- Update existing employee details  
- Delete employees by ID  
- Connects to a MySQL database using Spring Data JPA  
- Simple and well-structured RESTful API  

---

## 🛠️ Tech Stack

- **Backend Framework:** Spring Boot  
- **ORM:** Spring Data JPA (Hibernate)  
- **Database:** MySQL  
- **Build Tool:** Maven  
- **Java Version:** 17 (or compatible)  
- **IDE:** IntelliJ IDEA / Eclipse / VS Code  / SpringTools

---

## 📁 Project Structure

src/
├── main/
│ ├── java/com/example/demo/
│ │ ├── controller/ # REST Controllers
│ │ ├── service/ # Business Logic
│ │ ├── repository/ # JPA Repositories
│ │ └── entity/ # JPA Entities
│ └── resources/
│ ├── application.properties
│
└── test/


---

## ⚙️ Setup Instructions

### 1. Clone the repository

git clone https://github.com/<your-username>/employee-management-system-springboot.git
cd employee-management-system-springboot
2. Configure the database
Create a database in MySQL:


CREATE DATABASE employeedb;
Then update your src/main/resources/application.properties:

properties
Copy code
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
server.port=9080
3. Build and run the project

mvn clean install
mvn spring-boot:run

4. Access the application
Open your browser or API client (like Postman) and go to:


http://localhost:9090
🧩 API Endpoints
Method	Endpoint	Description
GET	/employees	Get all employees
GET	/employees/{id}	Get employee by ID
POST	/employees	Add a new employee
PUT	/employees/{id}	Update employee details
DELETE	/employees/{id}	Delete employee by ID

Example Request (POST):

json

{
  "name": "John Doe",
  "email": "john@example.com",
  "salary": 50000
}
🧠 Key Concepts
Layered Architecture: Controller → Service → Repository → Database

Spring Data JPA: Simplifies database operations

Dependency Injection: Reduces coupling between layers

Auto Configuration: Spring Boot auto-configures components


🧪 Testing
You can test endpoints using:

Postman

cURL

Or any REST client

Example:


curl -X GET http://localhost:9090/employees
📜 License
This project is open source and available under the MIT License.

👨‍💻 Author
Hemanth Reddy Palem
💼 GitHub: @Hemanth927
📧 Email: phemanthreddy927@gmail.com



---








