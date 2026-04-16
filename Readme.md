# Experiment 8 - Frontend Integration with JWT APIs

**Name:** Piyush  
**UID:** 23BAI70188  

---

## 📘 Description
This project demonstrates frontend integration with backend APIs using JWT-based authentication. A React-based UI is used to interact with Spring Boot backend APIs.

---

## 🎯 Objective
- Build a frontend UI using React  
- Integrate JWT-based login API  
- Store token in sessionStorage  
- Restrict access to protected routes  
- Implement logout functionality  

---

## 🧩 Features

### 🔐 Login Page
- User enters username and password  
- Calls backend API: `/login`  
- On success:
  - JWT token stored in sessionStorage  
  - Redirect to dashboard  

---

### 📊 Protected Dashboard
- Accessible only if token exists  
- Calls API: `/protected`  
- Displays secured data  

---

### 🔓 Logout
- Clears sessionStorage  
- Redirects to login page  

---

## 💻 Tech Stack
- React  
- Bootstrap  
- Material UI  
- Axios  
- Spring Boot (Backend)  

---

## ⚙️ How to Run

### ▶️ Run Backend
```bash
mvn spring-boot:run
