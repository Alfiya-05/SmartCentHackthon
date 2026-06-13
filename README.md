# 💰 SmartCent - AI-Powered Financial Literacy Coach

**SmartCent** is an AI-powered financial literacy platform designed to help students and young adults develop better money management skills. Powered by **Cashley**, an intelligent AI financial assistant, SmartCent provides personalized financial guidance, budgeting tools, expense tracking, and interactive learning experiences.

> **SmartCent — Where Every Cent Makes Sense.**

---

## 🚀 Features

### 🤖 Cashley AI Assistant

* Personalized financial guidance
* Budgeting and savings recommendations
* Spending analysis
* Financial literacy support
* Natural language conversations

### 💸 Budget Management

* Create and manage budgets
* Track monthly spending
* Monitor financial health

### 📊 Expense Tracking

* Record daily expenses
* Categorize transactions
* View spending insights

### 🎓 Financial Learning Hub

* Interactive learning modules
* Personal finance education
* Financial quizzes and challenges

### 🎤 Voice Assistant

* Speech-to-Text input
* Text-to-Speech responses
* Hands-free interaction with Cashley

---

## 🏗️ Architecture

```text
User
  │
  ▼
SmartCent Android App
  │
  ▼
Spring Boot Backend
  │
  ├── Budget Service
  ├── Expense Service
  ├── Learning Service
  └── AI Service
          │
          ▼
      Cashley AI
          │
          ▼
      OpenRouter LLM

Backend ↔ Database
Backend ↔ Azure Services
Voice Assistant ↔ Azure Cognitive Services
```

---

## 🛠️ Tech Stack

### Frontend

* Kotlin
* Jetpack Compose
* Android SDK

### Backend

* Java
* Spring Boot
* REST APIs

### AI

* OpenRouter API
* Large Language Models (LLMs)

### Cloud

* Microsoft Azure App Service
* Azure Cognitive Services
* Azure Key Vault
* Azure Monitor

### Database

* PostgreSQL / Azure SQL Database

---

## 📱 Project Structure

```text
SmartCent/
│
├── app/                    # Android Application
├── backend/                # Spring Boot Backend
├── docs/                   # Documentation
├── assets/                 # Images and Screenshots
└── README.md
```

---

## ⚙️ Installation

### Clone Repository

```bash
git clone https://github.com/your-username/smartcent.git
cd smartcent
```

### Backend Setup

```bash
cd backend
mvn spring-boot:run
```

### Android App Setup

1. Open project in Android Studio
2. Sync Gradle files
3. Run the application on an emulator or device

---

## 🌟 Future Enhancements

* AI-powered investment advisor
* Personalized financial planning
* Multilingual support
* Bank account integration
* Gamified financial challenges
* Financial goal prediction

---

## 👥 Team

Developed as part of an AI-powered financial literacy initiative to make financial education accessible, engaging, and personalized.

---

## 📄 License

This project is licensed under the MIT License.

---

### 💡 SmartCent — Empowering Financial Confidence Through AI
