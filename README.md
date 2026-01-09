# XML-Based Authentication REST Service

A Spring Boot RESTful web service that provides user authentication and
registration using a local XML file for persistence.  
Designed for Java 17 and built with clean object-oriented principles.

---

## Features

- User authentication via username and password
- User registration with XML persistence
- RESTful API design
- JAXB-based XML storage
- Java 17 compatible
- Clean controller-service-model architecture

---

## Technology Stack

- Java 17
- Spring Boot
- Maven
- Jakarta JAXB
- REST APIs
- XML persistence

---

## Project Architecture

auth-service/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── login.html
│   │       │   ├── register.html
│   │       │   └── css/styles.css
│   │       └── users.xml
│   └── test/
│       └── java/...AuthControllerTest.java
├── pom.xml
└── README.md

This layered architecture improves maintainability and separation of concerns.

---

## API Endpoints

### Authenticate User

**POST** `/api/auth/login`

```json
{
  "username": "admin",
  "password": "password123"
}
```

Responses

-200 OK – Authentication successful
-401 Unauthorized – Invalid credentials

### Register User

**POST** /api/auth/register

```json
{
  "username": "tevin",
  "password": "securepass",
  "email": "tevin@example.com"
}
```

-Responses
-200 OK – User registered
-409 Conflict – Username already exists

## XML Persistence

-User data is stored in a local XML file:

```xml
<users>
  <user>
    <username>admin</username>
    <password>password123</password>
    <email>admin@example.com</email>
  </user>
</users>
```

-JAXB is used for XML marshaling and unmarshaling.

### Security Disclaimer

-Passwords are stored in plain text for academic purposes only.
-Production systems should use password hashing (BCrypt/Argon2).

## Testing the Application (Front-End)

This application provides simple HTML and CSS pages that allow users to test
authentication and registration functionality through the browser.

---

### Start the Application

From the project root directory, run the following command:

```bash
./mvnw spring-boot:run
```

-Once started, the application will be available at:

<http://localhost:8080>

### Test User Registration

Open a web browser and navigate to:

<http://localhost:8080/register.html>

1. Enter a new username, password, and email address.
2. Click the Register button.

***Expected Result***

1. A success message is displayed on the page.
2. The user information is persisted to the users.xml file.
3. If the username already exists, an error message will be shown.

### Test User Login

1. Navigate to:
<http://localhost:8080/login.html>

2. Enter a valid username and password.
3. Click the Login button.

***Expected Result***

1. A success message is displayed for valid credentials.
2. An error message is displayed for invalid credentials.

### Verify XML Persistence

To verify that user data is being persisted correctly, open the following file:

***src/main/resources/users.xml***
-Newly registered users should appear in the XML file.

### Negative Test Cases

Use the following scenarios to test error handling:

1. Attempt to log in with an incorrect password.
2. Attempt to register a user with an existing username.
3. The application will display appropriate error messages for each case.

## Author

**Tevin Davis**  
Master of Science in Information Technology  
Software Application Development Concentration  

This project was developed as part of **IT 634 – Distributed Application Development**
and demonstrates RESTful web service design, XML-based persistence, and Java 17
compatibility using Spring Boot.

Tevin is focused on building backend and full-stack applications with an emphasis on
clean architecture, modern Java practices, and real-world problem solving.
