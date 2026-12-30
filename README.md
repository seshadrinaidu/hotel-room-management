# 🏨 Hotel Room Management REST API

<p align="center">
  <img src="https://readme-typing-svg.demolab.com?font=Georgia&weight=600&size=27&duration=3000&pause=1000&color=C9A66B&center=true&vCenter=true&width=800&lines=HOTEL+ROOM+MANAGEMENT;Manage+Rooms.+Simplify+Operations.;A+Java+Spring+Boot+REST+API" alt="Hotel Room Management animated heading" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-Spring%20Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" />
  <img src="https://img.shields.io/badge/API-REST-1F6FEB?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Operations-CRUD-C9A66B?style=for-the-badge" />
  <img src="https://img.shields.io/badge/Port-8431-333333?style=for-the-badge" />
</p>

## 📌 Project Overview

**Hotel Room Management REST API** is a backend application built with Java and Spring Boot to manage hotel room records through RESTful web services.

The application provides endpoints to add new rooms, retrieve room information, update existing room records, and delete rooms using their unique IDs.

It follows a controller-service architecture, separating HTTP request handling from service operations.

## ✨ Implemented Features

- 🛏️ Add new hotel room records.
- 📋 Retrieve all room records.
- 🔍 Find a room using its ID.
- ✏️ Update room information.
- 🗑️ Delete a room using its ID.
- 🔗 RESTful API design with HTTP methods.
- 🧩 Controller and service layer separation.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application framework |
| Spring Web | REST API development |
| Maven | Build and dependency management |

## 🏗️ Application Architecture

```mermaid
flowchart TD
    A["API Client / Postman"] -->|"HTTP Request"| B["HotelRoomController"]
    B -->|"Service Method Call"| C["HotelRoomService"]
    C -->|"Room Data / Result"| B
    B -->|"HTTP Response"| A

    style A fill:#F5E6CC,stroke:#C9A66B,color:#3D2B1F
    style B fill:#E8D5B7,stroke:#A67C52,color:#3D2B1F
    style C fill:#D6C2A1,stroke:#80613C,color:#3D2B1F
```

## 🌐 API Documentation

**Base URL**

```text
http://localhost:8431/hotelRooms
```

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/hotelRooms` | Add a new room |
| GET | `/hotelRooms` | Retrieve all rooms |
| GET | `/hotelRooms/getRoomById/{id}` | Retrieve a room by ID |
| PUT | `/hotelRooms/updateRoomById/{id}` | Update room details |
| DELETE | `/hotelRooms/deleteRoomById/{id}` | Delete a room by ID |

### 📩 Sample API Requests

**1. Add a Room**

```http
POST /hotelRooms
Content-Type: application/json
```

Provide a JSON request body matching the fields in `HotelRoomEntity`.

**2. Get All Rooms**

```http
GET /hotelRooms
```

**3. Get Room by ID**

```http
GET /hotelRooms/getRoomById/1
```

**4. Update Room**

```http
PUT /hotelRooms/updateRoomById/1
Content-Type: application/json
```

Provide the updated room details in the request body.

**5. Delete Room**

```http
DELETE /hotelRooms/deleteRoomById/1
```

## ⚙️ Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Maven
- IntelliJ IDEA or another Java IDE
- Postman for API testing

### Clone the Repository

```bash
git clone https://github.com/seshadrinaidu/hotel-room-management.git
```

### Navigate to the Project

```bash
cd hotel-room-management
```

### Build the Application

```bash
mvn clean install
```

### Run the Application

```bash
mvn spring-boot:run
```

The controller documents the API base URL as:

```text
http://localhost:8431
```

Ensure the application configuration and required dependencies are set up before starting the application.

## 🧪 API Testing

Use **Postman** to test the available endpoints:

- Create a room.
- Retrieve all rooms.
- Retrieve a room by ID.
- Update room details.
- Delete a room by ID.

## 🚀 Future Enhancements

- Room availability management.
- Room categories and pricing.
- Guest reservation management.
- Check-in and check-out operations.
- Input validation and centralized exception handling.
- Authentication and role-based access control.
- API documentation using Swagger / OpenAPI.

*These are potential future improvements, not currently confirmed features.*

## 👨‍💻 Developer

**Seshadri Naidu**  
Java Backend Developer | MCA Graduate

- GitHub: [@seshadrinaidu](https://github.com/seshadrinaidu)
- LinkedIn: [Seshadri Naidu](https://linkedin.com/in/seshadrinaidu/)

---

<p align="center">
  <b>Building reliable backend systems, one REST API at a time. ✨</b>
</p>
