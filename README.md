# User Notification Preference & Delivery API

A Spring Boot REST service that manages user notification preferences and simulates notification delivery across **EMAIL**, **SMS**, and **PUSH** channels.

---

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2.5 |
| ORM | Spring Data JPA / Hibernate |
| Database | MySQL 8+ |
| API Docs | SpringDoc OpenAPI (Swagger UI) |
| Mapping | ModelMapper 3.2 |
| Utilities | Lombok |

---

## Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8+ running locally

---

## Database Setup

```sql
CREATE DATABASE user_notification_db;
```

> The application uses `createDatabaseIfNotExist=true` so MySQL will create the database automatically if you have the right privileges.

Update credentials in `src/main/resources/application.properties` if yours differ from the defaults:

```properties
spring.datasource.username=root
spring.datasource.password=root
```

---

## Run Instructions

```bash
# 1. Clone the repository
git clone https://github.com/your-org/user_notification.git
cd user_notification

# 2. Build the project
mvn clean install -DskipTests

# 3. Run the application
mvn spring-boot:run
```

The server starts at **http://localhost:8080**

---

## Swagger UI

Open in your browser after starting the app:

```
http://localhost:8080/swagger-ui.html
```

Raw OpenAPI JSON:
```
http://localhost:8080/api-docs
```

---

## API Endpoints

### User Management — `/api/v1/users`

| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/v1/users` | Create a new user |
| GET | `/api/v1/users/{id}` | Get user by ID |
| GET | `/api/v1/users` | List all users |

### Notification Preferences — `/api/v1/preferences`

| Method | Path | Description |
|--------|------|-------------|
| PUT | `/api/v1/preferences/users/{userId}` | Enable/disable a channel |
| GET | `/api/v1/preferences/users/{userId}` | Get all preferences for a user |

### Notifications — `/api/v1/notifications`

| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/v1/notifications/send` | Send a notification |
| GET | `/api/v1/notifications/users/{userId}` | All notifications for a user |
| GET | `/api/v1/notifications/users/{userId}/status/{status}` | Filter by SENT / FAILED |
| GET | `/api/v1/notifications/users/{userId}/type/{type}` | Filter by EMAIL / SMS / PUSH |

---

## Sample API Requests & Responses

### 1. Create User

**Request**
```http
POST /api/v1/users
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+919876543210"
}
```

**Response — 201 Created**
```json
{
  "success": true,
  "message": "User created successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "+919876543210",
    "createdAt": "2025-01-15T10:30:00",
    "updatedAt": "2025-01-15T10:30:00"
  },
  "timestamp": "2025-01-15T10:30:00"
}
```

---

### 2. Get User by ID

**Request**
```http
GET /api/v1/users/1
```

**Response — 200 OK**
```json
{
  "success": true,
  "message": "User fetched successfully",
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "+919876543210",
    "createdAt": "2025-01-15T10:30:00",
    "updatedAt": "2025-01-15T10:30:00"
  },
  "timestamp": "2025-01-15T10:30:05"
}
```

---

### 3. Update Notification Preference (Enable EMAIL)

**Request**
```http
PUT /api/v1/preferences/users/1
Content-Type: application/json

{
  "notificationType": "EMAIL",
  "enabled": true
}
```

**Response — 200 OK**
```json
{
  "success": true,
  "message": "Preference updated successfully",
  "data": {
    "id": 1,
    "userId": 1,
    "notificationType": "EMAIL",
    "enabled": true,
    "createdAt": "2025-01-15T10:30:00",
    "updatedAt": "2025-01-15T10:35:00"
  },
  "timestamp": "2025-01-15T10:35:00"
}
```

---

### 4. Get All Preferences for a User

**Request**
```http
GET /api/v1/preferences/users/1
```

**Response — 200 OK**
```json
{
  "success": true,
  "message": "Preferences fetched successfully",
  "data": [
    { "id": 1, "userId": 1, "notificationType": "EMAIL", "enabled": true  },
    { "id": 2, "userId": 1, "notificationType": "SMS",   "enabled": false },
    { "id": 3, "userId": 1, "notificationType": "PUSH",  "enabled": false }
  ],
  "timestamp": "2025-01-15T10:36:00"
}
```

---

### 5. Send a Notification (Channel Enabled — SENT)

**Request**
```http
POST /api/v1/notifications/send
Content-Type: application/json

{
  "userId": 1,
  "notificationType": "EMAIL",
  "message": "Your order #12345 has been shipped!"
}
```

**Response — 200 OK**
```json
{
  "success": true,
  "message": "Notification processed successfully",
  "data": {
    "id": 1,
    "userId": 1,
    "notificationType": "EMAIL",
    "message": "Your order #12345 has been shipped!",
    "status": "SENT",
    "failureReason": null,
    "sentAt": "2025-01-15T10:40:00"
  },
  "timestamp": "2025-01-15T10:40:00"
}
```

---

### 6. Send a Notification (Channel Disabled — FAILED)

**Request**
```http
POST /api/v1/notifications/send
Content-Type: application/json

{
  "userId": 1,
  "notificationType": "SMS",
  "message": "Your OTP is 847291"
}
```

**Response — 200 OK**
```json
{
  "success": true,
  "message": "Notification processed successfully",
  "data": {
    "id": 2,
    "userId": 1,
    "notificationType": "SMS",
    "message": "Your OTP is 847291",
    "status": "FAILED",
    "failureReason": "Notification channel is disabled for this user",
    "sentAt": "2025-01-15T10:41:00"
  },
  "timestamp": "2025-01-15T10:41:00"
}
```

---

### 7. Get Notifications by Status

**Request**
```http
GET /api/v1/notifications/users/1/status/FAILED
```

**Response — 200 OK**
```json
{
  "success": true,
  "message": "Notifications fetched successfully",
  "data": [
    {
      "id": 2,
      "userId": 1,
      "notificationType": "SMS",
      "message": "Your OTP is 847291",
      "status": "FAILED",
      "failureReason": "Notification channel is disabled for this user",
      "sentAt": "2025-01-15T10:41:00"
    }
  ],
  "timestamp": "2025-01-15T10:45:00"
}
```

---

### 8. Error — User Not Found

**Response — 404 Not Found**
```json
{
  "success": false,
  "message": "User not found",
  "error": "User not found with ID: 99",
  "timestamp": "2025-01-15T10:50:00"
}
```

---

## Business Rules

- All notification channels are **disabled by default** when a user is created.
- A notification attempt to a **disabled channel** is recorded with status `FAILED`.
- Every notification attempt (success or failure) is **always persisted** in `notification_history`.
- Duplicate emails are **rejected** at creation time.

---

## Running Tests

```bash
# All tests (uses H2 in-memory — no MySQL needed)
mvn test

# Specific test class
mvn test -Dtest=UserServiceTest
mvn test -Dtest=UserControllerTest
mvn test -Dtest=UserRepositoryTest
```

---

## Project Structure

```
src/main/java/com/stackly/user_notification/
├── UserNotificationApplication.java
├── config/         OpenApiConfig, ModelMapperConfig
├── controller/     UserController, NotificationPreferenceController, NotificationController
├── dto/
│   ├── request/    CreateUserRequest, UpdatePreferenceRequest, SendNotificationRequest
│   └── response/   UserResponse, NotificationPreferenceResponse, NotificationResponse, ApiResponse
├── entity/         User, NotificationPreference, NotificationHistory
├── enums/          NotificationType, NotificationStatus
├── exception/      *NotFoundException, NotificationException, GlobalExceptionHandler
├── mapper/         UserMapper, NotificationPreferenceMapper, NotificationMapper
├── repository/     UserRepository, NotificationPreferenceRepository, NotificationHistoryRepository
├── service/        (interfaces) + impl/
└── util/           AppConstants, NotificationUtil
```