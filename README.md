# ✨ TaskNest

**Simple Task Tracker app but with authentication and other small features that make it little more advance then other simple task tracker app!** 🚀  

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen?style=for-the-badge&logo=github)](https://github.com/yourusername/TaskNest/actions)
[![Tech Stack](https://img.shields.io/badge/Tech_Stack-SpringBoot_|_React_|_PostgreSQL-blue?style=for-the-badge&logo=stackshare)](https://github.com/yourusername/TaskNest)
[![License](https://img.shields.io/badge/license-MIT-orange?style=for-the-badge&logo=open-source-initiative)](LICENSE)  
[![Google OAuth](https://img.shields.io/badge/Google_OAuth-Enabled-red?style=for-the-badge&logo=google)](#)
[![Java Mail](https://img.shields.io/badge/Email_Verification-Java_Mail-yellow?style=for-the-badge&logo=gmail)](#)
[![Docker Support](https://img.shields.io/badge/Docker-Ready-blue?style=for-the-badge&logo=docker)](#)

---

## 📌 Overview

**TaskNest** is your **digital nest** for all your tasks — a full-stack **Task Tracker App** built with  
**Spring Boot** for the backend and **React + Vite** for the frontend.  
It comes with **Google OAuth login**, **email verification** via Java Mail Sender, **Docker** deployment,  
and a **PostgreSQL** database to keep your data safe and secure.  

✨ Whether you’re a solo developer or part of a team, TaskNest helps you **organize, track, and achieve**.

---

## 🚀 Features

- 📝 **Task Management** – Create, update, delete, and view tasks with ease  
- 🔐 **Authentication** – Login via **Google OAuth 2.0** or traditional email/password  
- 📧 **Email Verification** – Java Mail Sender integration for secure onboarding  
- 🛡 **Secure APIs** – Spring Security with role-based access control  
- 📊 **Logging** – **SLF4J** integrated for better backend monitoring  
- 🧪 **API Testing** – Fully tested with **Postman**  
- 🐳 **Dockerized** – Backend and frontend ready for containerized deployment  
- 💾 **Reliable DB** – PostgreSQL as the database engine  

---

## 🛠 Tech Stack

### **Backend**
- ☕ Java 17+  
- ⚡ Spring Boot  
- 🔐 Spring Security + Google OAuth 2.0  
- 📧 Java Mail Sender  
- 🗄 PostgreSQL  
- 📝 SLF4J Logging  

### **Frontend**
- ⚛ React (Vite)  
- 🔄 Axios  
- 🎨 Tailwind CSS (optional styling choice)  

### **DevOps & Tools**
- 🐳 Docker  
- 📬 Postman  
- 🔧 Git & GitHub  

---

---

## ⚙️ Installation & Setup

### 📥 Clone the Repo

```bash
git clone https://github.com/your-username/TaskNest.git
cd TaskTracker
```

### **Backend (Spring Boot)**
```bash
cd tasktracker
# Update application.properties with your PostgreSQL credentials
mvn clean install
mvn spring-boot:run

Runs on → http://localhost:8080

---

### **Frontend (React + Vite)**
cd TaskTracker-Frontend
npm install
npm run dev

Runs on → http://localhost:5173

```

🔑 Authentication Flow
1 . Login via Google OAuth 2.0 or email/password

2 . If registering with email, you’ll receive a verification email

3 . Once verified, access all protected task APIs

---

🧪 API Testing (Postman)
A Postman collection is available in docs/postman_collection.json covering:

1 . Authentication APIs (Google OAuth, Email Login)

2 . Task and TaskList and Users CRUD APIs

---

📜 Logging
TaskNest uses SLF4J for structured logging.

• Development → Console output

• Production → Can be integrated with external log management tools

---
```
🗄 Database
PostgreSQL setup example:

CREATE DATABASE tasknest;

---
```
```
📜 SpringBoot Configuration -

Update application.properties:

properties-
spring.datasource.url=jdbc:postgresql://localhost:5432/tasknest
spring.datasource.username=your_username
spring.datasource.password=your_password
```
---

📄 License
This project is licensed under the MIT License. See the LICENSE file for details.

---

## 📬 Let’s Connect

- 📧 Email: [ayushgupta.codex.com](mailto:ayushgupta.codex.com)  
- 🐛 GitHub Issues: [TaskNest Issues](https://github.com/CodeXayush79/TaskNest/issues)  
- 🔗 Follow on LinkedIn: [@ayush-gupta004](https://www.linkedin.com/in/ayush-gupta004)
