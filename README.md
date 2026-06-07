# 💰 Expense Tracker

A full-stack web application to track and manage personal expenses, built with Spring Boot and deployed on AWS EC2.

## 🌐 Live Demo
👉 http://51.20.18.25:8081/

## 🛠️ Tech Stack
- **Backend:** Java, Spring Boot, Spring Data JPA, REST API
- **Database:** MySQL
- **Frontend:** HTML, CSS, JavaScript
- **Cloud:** AWS EC2 (Amazon Linux)
- **Build Tool:** Maven

## ✨ Features
- ➕ Add new expenses
- 📋 View all expenses
- 🔍 Filter by category and type
- ✏️ Edit expense details
- 🗑️ Delete expenses
- 📊 Summary view

## 🚀 API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/expenses | Get all expenses |
| POST | /api/expenses | Add new expense |
| PUT | /api/expenses/{id} | Update expense |
| DELETE | /api/expenses/{id} | Delete expense |

## ☁️ AWS Deployment
- Deployed on **AWS EC2** (eu-north-1)
- Database: **MySQL** running on EC2
- App runs on port **8081**

## 📦 How to Run Locally
```bash
git clone https://github.com/Sowmiya-14/expense-tracker.git
cd expense-tracker
mvn spring-boot:run
```

## 👩‍💻 Developer
**Sowmiya S** — Java Full Stack Developer | AWS Cloud Practitioner
- GitHub: [@Sowmiya-14](https://github.com/Sowmiya-14)
- LinkedIn: [sowmiya-s14](https://linkedin.com/in/sowmiya-s14)
