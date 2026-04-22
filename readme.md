# Spring Boot Generic Architecture Application

<p align="center">
  A simple, scalable Generic CRUD Architecture built with Spring Boot, following generic layered architecture principles.
</p>

---

## Overview

This project demonstrates a **generic CRUD architecture** using Spring Boot with a layered architecture.
It includes REST APIs, MSSQL database integration, DTO mapping, and Generic CRUD implementation.

---

## Architecture
### 🔹 Layers

* **Controller Layer**

    * Handles HTTP requests/responses
    * Maps endpoints (`/api/...`)

* **Service Layer**

    * Business logic
    * Validation and processing

* **Repository Layer**

    * Data access using Spring Data JPA
    * Interfaces with database

* **Entity Layer**

    * Domain models mapped to DB tables

* **DTO Layer**

    * Data transfer objects to decouple API & DB

---

### 🔄 Request Flow

```text
Client → Controller → Service → Repository → Database
       ←           ←           ←
```

---

## ⚙️ Tech Stack

* **Backend:** Spring Boot
* **Database:** MsSQL
* **ORM:** Hibernate (JPA)
* **Build Tool:** Maven
* **API Testing:** Postman

---

## 📂 Project Structure

```bash
src/
 ├── controller/
 ├── service/
 ├── dao/
 ├── entity/
 ├── dto/
 ├── configuration/
 └── constatnts/
 └── mapper/
```

---

## 🔗 API Endpoints

| Method | Endpoint                  | Description                       |
| ------ |---------------------------|-----------------------------------|
| GET    | /api/user                 | Get all users                     |
| GET    | /api/user/{id}            | Get item by ID                    |
| POST   | /api/user                 | Create new item                   |
| PUT    | /api/user/{id}            | Update item                       |
| DELETE | /api/user/{id}            | Delete item                       |
| DELETE | /api/user/findByAge/{age} | Find By Age Custom Implementation |
---

## General API Testing Strategy

### ✅ Example
1. Create Request Generic
<p align="center">
  <img src="images/create.png" width="600"/>
</p>
2. Find By Age Custom Implementation
<p align="center">
  <img src="images/age.png" width="600"/>
</p>

---

## 🧩 Generic CRUD Design

This project follows a reusable CRUD pattern:

```java
public interface GenericService<T, ID> {
    T save(T t);
    T getById(ID id);
    List<T> getAll();
    T update(T t);
    void delete(ID id);
}
```

---

## 📊 Features

* Clean layered architecture
* Generic CRUD implementation
* Exception handling
* Validation support
* Scalable design

---

## 🚀 Getting Started

### 1. Run Application

```bash
mvn spring-boot:run
```

### 2. Access API

```
http://localhost:8080/api/user
```

## Future Improvements

* Add authentication (JWT)
* Docker support
* CI/CD pipeline

---

## Architecture Created By:
Sanjeev Tamang

Pull requests are welcome. For major changes, open an issue first.
