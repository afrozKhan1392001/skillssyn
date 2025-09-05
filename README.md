
## 📘 `README.md` — SkillSync Backend

# SkillSync Backend 🧠

SkillSync is a scalable, full-stack job and talent matching platform built with Spring Boot. It enables candidates to apply for jobs, recruiters to manage postings, and admins to oversee platform activity — all powered by secure, modular APIs.

---

## 🚀 Features

- 🔐 JWT-based authentication and role-based access
- 🧍 User registration and login
- 📄 Job posting and filtering
- 📬 Application tracking and status updates
- 🛡️ Admin-level analytics and user management
- 📦 PostgreSQL + Flyway for schema versioning
- 🧪 Unit-tested with JUnit and Mockito

---

## 🧰 Tech Stack

| Layer        | Technology                     |
|--------------|--------------------------------|
| Backend      | Spring Boot 3.2.x              |
| Security     | Spring Security + JWT          |
| Database     | PostgreSQL + Flyway            |
| ORM          | Spring Data JPA + Hibernate    |
| Testing      | JUnit 5 + Mockito              |
| Dev Tools    | Lombok, DevTools               |
| Deployment   | Render / Railway (free tier)   |

---

## 📁 Project Structure

```
SkillSync-backend/
├── config/              # Security, JWT, CORS
├── controller/          # REST endpoints
├── dto/                 # Request/response payloads
├── exception/           # Global error handling
├── model/               # Entity classes
├── repository/          # JPA interfaces
├── service/             # Business logic
├── resources/
│   ├── application.properties
│   └── db/migration/    # Flyway SQL migrations
└── test/                # Unit tests
```

---

## 🛠️ Setup Instructions

### 1. Clone the repo
```bash
git clone https://github.com/your-username/skillsync-backend.git
cd skillsync-backend
```

### 2. Configure PostgreSQL
Update `application.properties` with your DB credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/skillsync
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### 3. Run the app
```bash
./mvnw spring-boot:run
```

### 4. Access API
- Base URL: `http://localhost:8080/api`
- Swagger (optional): `/swagger-ui.html`

---

## 🧪 Running Tests

```bash
./mvnw test
```

---

## 🌍 Deployment

SkillSync backend can be deployed for free using:
- [Render](https://render.com/)
- [Railway](https://railway.app/)
- [Supabase](https://supabase.com/) for PostgreSQL hosting

---

## 🙋 Author

**Afroz Khan**  
📍 Bhopal, India  
🎓 Java BackEnd Developer
💼 Passionate about scalable software, cloud, and product thinking  
🔗 [LinkedIn](https://www.linkedin.com/in/your-profile) | [GitHub](https://github.com/your-username)


