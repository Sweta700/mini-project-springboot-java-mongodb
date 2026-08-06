# 📖 Journal Application (Backend)

A RESTful backend service built using **Java**, **Spring Boot**, and **MongoDB**. This application allows users to perform complete CRUD operations on journal entries with robust exception handling and linked database collections.

---

## 🛠️ Tech Stack & Concepts Used

* **Java & Spring Boot:** Backend framework for creating REST APIs.
* **MongoDB:** NoSQL database used for flexible data storage.
* **Spring Data MongoDB:** For repository interactions and linked collection handling.
* **ResponseEntity:** Used across API controllers for proper HTTP status codes and error handling.
* **Environment Security:** Secured database credentials and application configurations.

---

## ✨ Features

* **Complete CRUD Operations:** Create, Read, Update, and Delete journal entries.
* **Error & Exception Handling:** Structured API responses using `ResponseEntity` (e.g., `200 OK`, `400 Bad Request`, `404 Not Found`).
* **Linked Collections:** User and Journal Entry collections linked using `@DBRef` relational references in MongoDB.

---

## 📂 Repository Structure

```text
journal-app-backend/
└── journalapp/
    ├── controller/      # REST API Controllers
    ├── entity/          # MongoDB Model / DB Collections
    ├── repository/      # Spring Data Mongo Repositories
    └── service/         # Business Logic Layer
```
## 🚀 How to Run Locally

### Prerequisites
* **Java JDK:** Version 17 or higher
* **Maven:** Installed and configured
* **MongoDB:** Local instance or MongoDB Atlas connection

### Steps
* **Step 1:** Clone the repository:
  * `git clone https://github.com/Sweta700/journal-app-backend.git`
* **Step 2:** Open project folder:
  * `cd journal-app-backend`
* **Step 3:** Configure database credentials in `src/main/resources/application.properties`
* **Step 4:** Run the application using Maven:
  * `mvn spring-boot:run`

---
***Designed and developed by Sweta.***
