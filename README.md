# 📚 Personal Knowledge Assistant

An AI-powered document assistant built using **Spring Boot**, **MySQL**, **Google Gemini AI**, and **Vanilla JavaScript**. The application allows users to upload PDF documents, store their contents in a database, and ask questions based on the uploaded documents using Google's Gemini AI.

---

## 🚀 Features

- 📄 Upload PDF documents
- 🔍 Extract text using Apache PDFBox
- 💾 Store extracted content in MySQL
- 🤖 Ask questions using Google Gemini AI
- 📂 View all uploaded documents
- 🗑️ Delete uploaded documents
- 📱 Responsive and modern user interface
- ⚠️ File validation and user-friendly error handling
- 🔄 Dynamic frontend updates without page refresh

---

## 🛠️ Tech Stack

### Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate ORM
- Apache PDFBox
- Maven

### Database

- MySQL

### Frontend

- HTML5
- CSS3
- JavaScript (Vanilla)

### AI Integration

- Google Gemini API

---

## 🏗️ Project Architecture

```
                +----------------------+
                |      Frontend        |
                | HTML • CSS • JS      |
                +----------+-----------+
                           |
                           |
                    REST API Calls
                           |
                           v
                +----------------------+
                |   Spring Boot API    |
                | Controller Layer     |
                +----------+-----------+
                           |
                           v
                +----------------------+
                |   Service Layer      |
                | Business Logic       |
                +----------+-----------+
                           |
                           v
                +----------------------+
                | Repository Layer     |
                | Spring Data JPA      |
                +----------+-----------+
                           |
          +----------------+----------------+
          |                                 |
          v                                 v
   Google Gemini API                  MySQL Database
```

---

## 📌 REST APIs

### Upload PDF

```
POST /upload
```

Uploads a PDF, extracts its content, and stores it in MySQL.

---

### Ask AI

```
POST /ask
```

Sends the uploaded document content along with the user's question to Google Gemini AI and returns the generated answer.

---

### View Uploaded Documents

```
GET /documents
```

Returns all uploaded PDF filenames.

---

### Delete Document

```
DELETE /documents/{id}
```

Deletes a document from the database.

---

## 📂 Project Structure

```
src
 ├── controller
 │      PdfController.java
 │
 ├── service
 │      PdfService.java
 │      GeminiService.java
 │
 ├── repository
 │      PdfDocumentRepository.java
 │
 ├── model
 │      PdfDocument.java
 │
 ├── dto
 │      PdfDocumentDTO.java
 │
 └── resources
        application.properties
```

---

## ⚙️ Installation

### Clone the repository

```bash
git clone https://github.com/yourusername/personal-knowledge-assistant.git
```

### Open the project

Open the project using VS Code or IntelliJ IDEA.

### Configure MySQL

Update your `application.properties`.

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/personal_knowledge_assistant
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

### Configure Gemini API

Add your Gemini API key inside the application configuration.

### Run the project

```bash
mvn spring-boot:run
```

Open:

```
http://localhost:8080
```

---

## 🔮 Future Improvements

- Retrieval-Augmented Generation (RAG)
- Vector Database Integration
- Support for DOCX and TXT files
- User Authentication
- Chat History
- Multiple Document Collections
- Document Search
- Dark Mode
- Cloud Storage Integration

---

## 📖 What I Learned

Through this project I learned:

- Spring Boot REST API development
- Layered Architecture (Controller, Service, Repository)
- Spring Data JPA and Hibernate ORM
- MySQL integration
- File upload handling
- PDF text extraction using Apache PDFBox
- Google Gemini AI integration
- Frontend and backend communication using Fetch API
- Asynchronous JavaScript
- CRUD operations
- Exception handling
- Responsive UI design

---

## Author

**Dharshini Shivani B**

Electronics and Instrumentation Engineering

Passionate about Java, Spring Boot, AI, and Full Stack Development.

GitHub: https://github.com/dhshivani

LinkedIn: https://linkedin.com/in/dharshini-shivani
