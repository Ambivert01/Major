# College Management System (CMIS)

Full‑stack College Management System for major project: user registration/login, student marks search, course details, and fees details with secure REST APIs and React UI.

---

## 1. Tech Stack

**Backend**

- Java 17
- Spring Boot 3 (Web, Security, Data JPA, Validation)
- MySQL
- JWT authentication
- Swagger / OpenAPI (springdoc)
- JUnit + Mockito
- Maven

**Frontend**

- React
- TypeScript
- Vite
- React Router
- Axios
- CSS

---

## 2. Features (as per problem statement)

### 2.1 Authentication

- User Registration (New User? Create Account) with:
  - Email
  - Password
  - Confirm password (checked on frontend)
- Duplicate email par message:
  - “User is already registered. Please login to the application.”
- User Login with email + password.
- JWT token generate hota hai, header me `Authorization: Bearer <token>`.
- Token expiry time configurable (property file se).

### 2.2 Student Marks Details

- Student ko **roll number** se search kar sakte ho.
- Internal marks + external/end exam marks show hote hain.
- API:
  - `GET /api/v1/students/roll/{rollNumber}`

### 2.3 Course Details

- Saare courses ki list with:
  - Course code
  - Course name
  - Credits
- API:
  - `GET /api/v1/courses`

### 2.4 Fees Details

- Har student ke liye:
  - Total fee
  - Paid amount
  - Balance amount
- API:
  - `POST /api/v1/fees` (create/update)
  - `GET /api/v1/fees/student/{studentId}`

---

## 3. Project Structure

```text
college-management-system/
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/java/com/example/cms/
│       │   ├── CollegeManagementApplication.java
│       │   ├── config/         # Security, JWT, Swagger, logging
│       │   ├── controller/v1/  # Auth, Student, Course, Fee controllers
│       │   ├── dto/            # Request/response DTOs
│       │   ├── entity/         # User, Role, Student, Course, Fee
│       │   ├── repository/     # JPA repositories
│       │   ├── service/        # Interfaces
│       │   ├── service/impl/   # Implementations
│       │   ├── exception/      # GlobalExceptionHandler, custom exceptions
│       │   └── util/           # Mapper utility
│       └── main/resources/
│           ├── application.properties
│           └── logback-spring.xml
└── frontend/
    ├── package.json
    ├── tsconfig.json
    ├── public/
    │   └── index.html
    └── src/
        ├── index.tsx
        ├── App.tsx
        ├── api/client.ts        # Axios client with JWT
        ├── pages/               # Login, Register, Dashboard, StudentMarks, Courses, Fees
        ├── components/          # NavBar, ProtectedRoute
        └── styles/main.css

4. Backend Setup & Run
4.1 Requirements

    Java 17

    Maven

    MySQL

4.2 Database setup

1. MySQL me login karke ye command chalao:
CREATE DATABASE cmsdb;

2. File: backend/src/main/resources/application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/cmsdb?useSSL=false&serverTimezone=UTC
spring.datasource.username=YOUR_DB_USER
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT
security.jwt.secret=ThisIsASecretKeyForJwtTokenGenerationChangeMe1234
security.jwt.expiration-ms=3600000

# Logging
logging.level.root=INFO
logging.level.com.example.cms=DEBUG

server.port=8080

YOUR_DB_USER aur YOUR_DB_PASSWORD ko apne MySQL ke actual user/password se replace karo.

4.3 Build & run (local)

Terminal:
cd college-management-system/backend

# dependencies download + tests run
mvn clean install

# application run
mvn spring-boot:run

Run hone ke baad:

API base URL: http://localhost:8080/api/v1
Swagger UI: http://localhost:8080/swagger-ui/index.html

5.2 Install dependencies

bash
cd college-management-system/frontend
npm install

5.3 Run dev server

bash
npm run dev

Terminal output me jo URL aaye (for example http://localhost:5173) use browser me open karo.

    Note: Backend http://localhost:8080 pe chal raha hona chahiye.
5.2 Install dependencies

bash
cd college-management-system/frontend
npm install

5.3 Run dev server

bash
npm run dev

Terminal output me jo URL aaye (for example http://localhost:5173) use browser me open karo.

Note: Backend http://localhost:8080 pe chal raha hona chahiye.

6. Basic Usage Flow

    Browser me frontend URL open karo (e.g. http://localhost:5173).

    Register page:

        Email, Password, Confirm Password bhar ke new user create karo.

    Login page:

        Email + Password se login karo (JWT token save hota hai).

    Dashboard se:

        Student Marks page:

            Roll number daal ke student marks search karo.

        Courses page:

            Saare courses ki list dekho.

        Fees page:

            Student ID daal ke fee details (total, paid, balance) dekho.

7. Security & Other Details

    JWT based authentication:

        Login ke baad token localStorage me save hota hai.

        Protected routes call karte waqt Axios interceptor header me token attach karta hai.

    API versioning:

        Sab endpoints /api/v1/... ke under rakhe gaye hain.

    Logging:

        logback-spring.xml se basic console logging configured hai.

    Exception handling:

        GlobalExceptionHandler user‑friendly JSON error messages return karta hai.

8. Optional: Docker Commands
Backend Docker

bash
cd college-management-system/backend
mvn clean package
docker build -t cms-backend .
docker run -p 8080:8080 --name cms-backend cms-backend

Frontend Docker

bash
cd college-management-system/frontend
npm install
npm run build
docker build -t cms-frontend .
docker run -p 80:80 --name cms-frontend cms-frontend

Browser me http://localhost open karke frontend dekh sakte ho (backend 8080 pe chalna chahiye).