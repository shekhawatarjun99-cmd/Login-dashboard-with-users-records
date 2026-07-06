# 🔐 Spring Boot Login & User Management System

A secure and responsive Login & User Management System built using **Spring Boot**, **MySQL**, **HTML**, **CSS**, and **Spring Security**. The application provides user authentication, password encryption with **BCrypt**, and complete **CRUD operations** through REST APIs and backend services.

## 🚀 Features

* User Registration
* Secure User Login
* Password Encryption using BCrypt
* CRUD Operations (Create, Read, Update, Delete)
* RESTful API Integration
* MySQL Database Connectivity
* Form Validation
* Responsive User Interface
* Layered Architecture (Controller, Service, Repository)

## 🛠️ Tech Stack

### Backend

* Java 17+
* Spring Boot
* Spring MVC
* Spring Data JPA (Hibernate)
* Spring Security
* REST API
* Maven

### Database

* MySQL

### Frontend

* HTML5
* CSS3

### Security

* BCrypt Password Encryption

## 📂 Project Structure

```text
src
├── main
│   ├── java
│   │   ├── controller
│   │   ├── service
│   │   ├── repository
│   │   ├── entity
│   │   ├── dto
│   │   ├── config
│   │   └── security
│   └── resources
│       ├── templates
│       ├── static
│       └── application.properties
└── test
```

## ⚙️ Prerequisites

* Java 17 or later
* Maven
* MySQL Server
* IntelliJ IDEA, Eclipse, or VS Code

## 🚀 Getting Started

### Clone the Repository

```bash
git clone https://github.com/your-username/your-repository.git
cd your-repository
```

### Configure MySQL

Update the database configuration in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/login_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Build the Project

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

Open your browser and visit:

```text
http://localhost:8080
```

## 📡 REST API Operations

The application supports CRUD operations through REST APIs, including:

* Create User
* Get User(s)
* Update User
* Delete User


* Login Page
* Registration Page
* Dashboard
* User Management Page
* Database Table (Optional)

## 🔮 Future Enhancements

* Role-Based Authentication (Admin/User)
* JWT Authentication
* Forgot Password & Email Verification
* Profile Management
* Pagination & Search
* Audit Logging
* Docker Deployment

## 🤝 Contributing

Contributions are welcome! Feel free to fork the repository and submit a pull request.

## 📄 License

This project is intended for learning and educational purposes.

## 👨‍💻 Author

**Arjun singh Shekhawat**
