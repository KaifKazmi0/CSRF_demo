## 🚀 Architecture & Security

This project demonstrates a **Spring Boot backend deployed with NGINX reverse proxy and load balancing**, along with **Spring Security concepts like CSRF protection**.

---

### 🔧 Setup

* Multiple Spring Boot instances can be deployed using Docker
* NGINX acts as a **reverse proxy** and routes traffic to backend services
* Supports **horizontal scaling**
* Backend secured using **Spring Security**

---

### 🧠 Flow

Client → NGINX → Spring Boot Instances → Database

---

### 🔐 Security Features

* Implemented **Spring Security filter chain**
* Configured **route-based authorization**
* Demonstrated **CSRF (Cross-Site Request Forgery) protection**
* Tested behavior of:

  * Protected vs public endpoints
  * POST requests with and without CSRF
* Understood how CSRF affects **state-changing requests (POST/PUT/DELETE)**

---

### ⚡ Key Learnings

* Difference between **authentication and authorization**
* How **CSRF tokens protect against malicious requests**
* Why CSRF is often disabled in **stateless APIs (JWT-based systems)**
* Integration of **security + infrastructure (NGINX)**

---

### ⚡ Features

* Reverse Proxy using NGINX
* Load Balancing (multi-instance backend ready)
* REST APIs with Spring Boot
* Secure endpoints using Spring Security
* CSRF handling and testing

---

### 📌 Example Endpoints

* `GET /public` → Public endpoint (no authentication)
* `POST /postMethod` → State-changing request (CSRF relevant)

---

### 🛠️ Tech Stack

* Spring Boot
* Spring Security
* NGINX
* Docker (for scaling setup)
