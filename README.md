![image](src/main/resources/images/Banner.png)

[![version](https://img.shields.io/badge/version-v1.0.0-blue)](#)
[![language](https://img.shields.io/badge/language-Java_17-f6de39)](#)
[![os](https://img.shields.io/badge/os-Linux,_Windows,_MacOS-bb54a2)](#)
[![framework](https://img.shields.io/badge/framework-SpringBoot_3.4.3-33975f)](#)
[![db](https://img.shields.io/badge/database-PostgreSQL-316192)](#)
[![security](https://img.shields.io/badge/security-JWT_Auth-f8a033)](#)
[![rbac](https://img.shields.io/badge/RBAC-Admin,_User-724cc1)](#)
[![payments](https://img.shields.io/badge/payments-Stripe-635bff)](#)
[![notifications](https://img.shields.io/badge/notifications-Telegram_Bot-26A5E4)](#)
[![doc](https://img.shields.io/badge/documented-Swagger_3.2.5-f89e29)](#)
[![cicd](https://img.shields.io/badge/CI%20CD%20Ready-ff6015)](#)
[![tested](https://img.shields.io/badge/tested-With_JUnit_&_Mockito-9479e9)](#)
[![free](https://img.shields.io/badge/free_for_non_commercial_use-brightgreen)](#)

---

## :page_with_curl: Sections:

* [Contacts](#telephone_receiver-contacts)
* [Shared Links](#link-shared-links)
* [Introduction](#mag-introduction)
* [Technologies Stack](#floppy_disk-technologies-stack)
* [Architecture Overview](#memo-architecture-overview)
* [Backend Structure](#memo-backend-structure)
* [Endpoints](#round_pushpin-endpoints)
* [Database Schema Relationship Diagram](#dart-database-schema-relationship-diagram)
* [Postman Collections](#package-postman-collections)
* [How to Clone and Run the Project](#-how-to-clone-and-run-the-project)

---

## :telephone_receiver: Contacts:

[![image](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/SSXcorp)
[![image](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/bohdan-dimov-043816205)
[![image](https://img.shields.io/badge/Gmail-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:bohdandimov94@gmail.com)

> [!NOTE]
> For business inquiries, contact: **bohdandimov94@gmail.com**

---

## :link: Shared Links:

1. [Swagger link](#)
2. [GitHub repository](https://github.com/SSX-booking/booking-app)
3. [Public Postman endpoints](https://www.postman.com/starlight-ssx/workspace/bookingapp-ssx/collection/17715692-5158a45b-6660-4bf8-90cc-e42b6986bcf0?action=share&creator=17715692)

---

## :mag: Introduction

**Booking App** is a modern Spring Boot–based web application designed to help customers **book apartments**, **manage payments**, and **track their bookings** easily and securely.  
It provides an **admin panel** for managing accommodations, a **Stripe payment system** for secure transactions, and **Telegram bot integration** to notify the support team about booking updates.

The project follows a clean, scalable backend architecture with strong authentication, role-based access, and flexible modularity — making it suitable for future extensions (like PayPal integration, new providers, or messaging systems).

---

## :floppy_disk: Technologies Stack
![image](https://img.shields.io/badge/apache_maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![image](https://img.shields.io/badge/Spring-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![image](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![image](https://img.shields.io/badge/Hibernate-59666C?style=for-the-badge&logo=Hibernate&logoColor=white)
![image](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=Swagger&logoColor=white)
![image](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=Spring-Security&logoColor=white)
![image](https://img.shields.io/badge/JWT-000000?style=for-the-badge&logo=JSON%20web%20tokens&logoColor=white)
![image](https://img.shields.io/badge/Gmail-D14836?style=for-the-badge&logo=gmail&logoColor=white)
![image](https://img.shields.io/badge/Junit5-25A162?style=for-the-badge&logo=junit5&logoColor=white)


[![My Skills](https://skillicons.dev/icons?i=java,spring,postgresql,maven,docker,postman,linux)](#)

* **Java (17)**
* **Spring Boot (3.4.3)**
  - Web
  - Data JPA
  - Security
  - Validation
* **PostgreSQL (42.7.5)**
* **Liquibase** (DB versioning)
* **MapStruct (1.6.3)**
* **Lombok (1.18.36)**
* **JWT (0.12.5)**
* **Stripe SDK (29.0.0)**
* **Dotenv** (for environment management)
* **Spring Mail** (email verification system)
* **Telegram Bot integration** (for internal notifications)
* **JUnit / Mockito / Testcontainers** (for testing)
* **Maven** (build & dependency management)
* **Docker** (containerization ready)

---

## :memo: Architecture Overview

The app uses a **Layered Architecture** pattern for clarity, scalability, and testability.

- **Controller Layer** → Exposes REST endpoints, handles HTTP requests & responses.
- **Service Layer** → Contains business logic, coordinates between repositories and controllers.
- **Repository Layer** → Handles persistence via Spring Data JPA.
- **Model Layer** → Entity definitions for database mapping.
- **DTO Layer** → Data Transfer Objects to isolate the internal model from external clients.
- **Mapper Layer** → Uses MapStruct to convert between entities and DTOs.
- **Security Layer** → Implements JWT authentication and role-based access control.
- **Integration Layer** → Manages Stripe payment API and Telegram Bot notifications.

---

## :memo: Backend Structure
**External API:**

![image](https://img.shields.io/badge/PayPal-00457C?style=for-the-badge&logo=paypal&logoColor=white)
![image](https://img.shields.io/badge/Stripe-626CD9?style=for-the-badge&logo=Stripe&logoColor=white)
![image](https://img.shields.io/badge/Telegram-2CA5E0?style=for-the-badge&logo=telegram&logoColor=white)
![image](https://img.shields.io/badge/Grafana-F2F4F9?style=for-the-badge&logo=grafana&logoColor=orange&labelColor=F2F4F9)
![image](https://img.shields.io/badge/Prometheus-000000?style=for-the-badge&logo=prometheus&labelColor=000000)



![BackendSystem2.jpg](src/main/resources/images/BackendSystem2.jpg)

> [!INFO]
> Telegram notifications implemented via chatbot for support team with all required data about booking and accommodation
---

## :round_pushpin: Endpoints

### **AuthenticationController**
Endpoints for user registration, login, and email verification.

| Method | Endpoint | Description | Role |
|--------|-----------|--------------|------|
| **POST** | `/registration` | Register new user | Public |
| **POST** | `/login` | Authenticate existing user | Public |
| **POST** | `/verify-email` | Verify user email via code | User |
| **POST** | `/resend-code` | Resend verification code | User |

---

### **UserController**
Manage user profile and role updates.

| Method | Endpoint | Description | Role |
|--------|-----------|-------------|------|
| **PUT** | `/users/{id}/role` | Update user role | Admin |
| **GET** | `/users/me` | Get current user info | User/Admin |
| **PATCH** | `/users/me` | Update current user profile | User/Admin |

---

### **AccommodationController**
Manage accommodations (apartments).

| Method | Endpoint | Description | Role |
|--------|-----------|-------------|------|
| **POST** | `/accommodations` | Add new accommodation | Admin |
| **GET** | `/accommodations` | List all accommodations (paginated) | User/Admin |
| **GET** | `/accommodations/{id}` | Get accommodation by ID | User/Admin |
| **PUT** | `/accommodations/{id}` | Update accommodation | Admin |
| **DELETE** | `/accommodations/{id}` | Delete accommodation | Admin |

---

### **BookingController**
Create, manage, and cancel bookings.

| Method | Endpoint | Description | Role |
|--------|-----------|-------------|------|
| **POST** | `/bookings` | Create a new booking | User/Admin |
| **GET** | `/bookings` | View bookings by userId/status | Admin |
| **GET** | `/bookings/my` | Get current user’s bookings | User/Admin |
| **GET** | `/bookings/{id}` | Get booking by ID | User/Admin |
| **PUT** | `/bookings/{id}` | Update booking | User/Admin |
| **DELETE** | `/bookings/{id}` | Delete booking | User/Admin |

---

### **PaymentController**
Stripe-powered payment flow and session management.

| Method | Endpoint | Description | Role |
|--------|-----------|-------------|------|
| **GET** | `/payments/all` | Get all current user’s payments | User/Admin |
| **GET** | `/payments` | Get all payments by userId | Admin |
| **POST** | `/payments` | Create payment session | User/Admin |
| **GET** | `/payments/success` | Handle successful payment | User/Admin |
| **GET** | `/payments/cancel` | Handle cancelled payment | User/Admin |
| **POST** | `/payments/{paymentId}/renew` | Renew expired payment | User/Admin |

---
## :dart: Database Schema Relationship Diagram

![DiagramBackend.jpg](src/main/resources/images/BookingAppDatabaseSchema.jpg)

> [!TIP]
> Liquibase manages schema migrations. Tables for changelogs (databasechangelog, databasechangeloglock) are excluded from the diagram for clarity.

---

## :package: Postman Collections

You can explore and test all endpoints using this public Postman collection:  
[![My Skills](https://skillicons.dev/icons?i=postman)](https://www.postman.com/starlight-ssx/bookstorepublic/collection/qi0c19s/booking-app?action=share&creator=17715692)

> [!WARNING]
> To access protected endpoints, set the **Authorization** type to `Bearer Token` and use a valid JWT token from `/login` response.

---

## 📥 How to Clone and Run the Project

1️⃣ **Clone the Repository**

```bash
git clone https://github.com/SSX-booking/booking-app.git
cd booking-app
```

2️⃣ **Ensure Dependencies**

Make sure you have installed:
```properties
Java JDK 17+

Maven 3.8+

PostgreSQL
```
Check using next commands in console:

```bash
java --version
mvn --version
psql --version
```

3️⃣ **Configure Database**

Update your application.properties (and .env) with your local credentials:

Application.properties file:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/booking_app
spring.datasource.username=your_user
spring.datasource.password=your_password
```
>[!NOTE]
>Adjust your .env file before building Docker images:

.env file:
```properties
TELEGRAM_BOT_TOKEN=bot_token_example
TELEGRAM_CHAT_ID=chat_id_example
PAYMENT_SUCCESS=http://localhost:8080/payments/success
PAYMENT_CANCELED=http://localhost:8080/payments/cancel
STRIPE_SECRET_KEY=stripe_secret_example

SPRING_LOCAL_PORT=8088
SPRING_DOCKER_PORT=8080
DEBUG_PORT=5005
```

>[!TIP]
>You may need to adjust port where you run your application

4️⃣ **Run the App**

```bash
mvn clean package
mvn spring-boot:run
```

5️⃣ Access Swagger

[![image](https://img.shields.io/badge/Swagger-85EA2D?style=for-the-badge&logo=Swagger&logoColor=white)](http://localhost:8080/swagger-ui/index.html#/)

or

http://localhost:8080/swagger-ui/index.html#/

>[!WARNING]
>You may need to adjust port here

🐳 **Docker Setup (Optional)**

```bash
docker-compose up --build
```

☁️ **Deployment**

AWS deployment planned for production rollout with:

* EC2 hosting

* RDS PostgreSQL

* S3 for media storage

* CloudWatch monitoring

---

❤️ Special Thanks
Huge appreciation to all contributors, and the open-source community.
This app showcases clean architecture, robust testing, and secure integration with third-party payment systems, notification systems and metrics analyzers.

✉️ Feedback
If you have ideas for improvement, bug reports, or collaboration proposals — reach out via:
📧 bohdandimov94@gmail.com
🐙 GitHub: @SSX-booking

⭐ Don’t forget to star the repository if you found it helpful! ⭐

---

[![image](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/SSXcorp)
[![image](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/bohdan-dimov-043816205)
[![image](https://img.shields.io/badge/Gmail-D14836?style=for-the-badge&logo=gmail&logoColor=white)](mailto:bohdandimov94@gmail.com)
