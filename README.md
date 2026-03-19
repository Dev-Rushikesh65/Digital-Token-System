# 🎫 Digital Token System

A console-based **Queue Management System** built with **Java**, **JDBC**, and **MySQL**. It automates the token/ticket system used in banks, hospitals, and government offices — replacing manual queues with a digital solution.

---

## 📸 Features

| Feature | Description |
|---|---|
| 🎟️ Generate Token | Creates a new token with auto-incremented ID, stored in MySQL |
| ⏭️ Call Next Token | Admin serves the next person in queue (FIFO) |
| ❌ Cancel Token | Remove a specific token from the queue using Iterator |
| 📋 Show Queue | Display all currently waiting tokens |
| ⏱️ Waiting Time | Estimate wait time based on queue position |
| 📜 Full History | View all tokens (Waiting / Serving / Cancelled) from DB |

---

## 🏗️ Project Structure

```
digital-token-system/
│
├── Backend/
│   ├── Main.java           # Entry point — User & Admin CLI menus
│   ├── Token.java          # Entity / POJO class
│   ├── TokenService.java   # Business logic + Queue management
│   ├── TokenDAO.java       # Data Access Object (JDBC CRUD)
│   └── DBConnection.java   # MySQL connection utility
│
└── README.md
```

---

## 🧩 Architecture

```
Main.java  (Presentation Layer)
     │
     ▼
TokenService.java  (Business / Service Layer)
     │
     ▼
TokenDAO.java  (Data Access Layer)
     │
     ▼
DBConnection.java → MySQL Database
```

---

## 🛠️ Tech Stack

- **Language:** Java SE
- **Database:** MySQL 8.x
- **Connectivity:** JDBC (Java Database Connectivity)
- **Collections:** `Queue<Token>` backed by `LinkedList`
- **UI:** Console / CLI using `Scanner`

---

## 🗄️ Database Setup

1. Create the database and table in MySQL:

```sql
CREATE DATABASE digital_token;

USE digital_token;

CREATE TABLE tokens (
    token_id       INT          AUTO_INCREMENT PRIMARY KEY,
    status         VARCHAR(20)  NOT NULL,
    counter_number INT          DEFAULT 0
);
```

2. Update credentials in `DBConnection.java` if needed:

```java
con = DriverManager.getConnection(
    "jdbc:mysql://localhost:3307/digital_token",
    "root",      // your username
    "root"       // your password
);
```

> ⚠️ Default port is **3307**. Change to `3306` if you're using the standard MySQL port.

---

## ▶️ How to Run

### Prerequisites
- Java JDK 8 or above
- MySQL Server running
- MySQL JDBC Driver (`mysql-connector-java.jar`) added to classpath

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/your-username/digital-token-system.git
cd digital-token-system

# 2. Set up the database (see Database Setup section above)

# 3. Compile
javac -cp ".;mysql-connector-java-8.x.x.jar" Backend/*.java

# 4. Run
java -cp ".;mysql-connector-java-8.x.x.jar" Backend.Main
```

> On Linux/macOS, replace `;` with `:` in the classpath.

---

## 🖥️ Usage

```
=================================
        DIGITAL TOKEN SYSTEM
=================================
1. User Panel
2. Admin Panel
3. Exit
=================================
```

### User Panel
- **Generate Token** — Get a new token number
- **Show Queue** — See how many people are ahead
- **Waiting Time** — Enter your token ID to see estimated wait

### Admin Panel (Login: `admin` / `1234`)
- **Call Next** — Serve the next token (assigned to Counter 1 or 2)
- **Cancel Token** — Remove a token by ID
- **Show Queue** — View live queue
- **History** — View all tokens ever created

---

## 📐 OOP Concepts Used

| Concept | Where Applied |
|---|---|
| **Encapsulation** | `Token.java` — private fields, public getters/setters |
| **Abstraction** | Service & DAO layers hide complexity from `Main` |
| **Single Responsibility** | Each class has exactly one role |
| **Layered Architecture** | Presentation → Service → DAO → DB |
| **DAO Design Pattern** | `TokenDAO` separates DB logic from business logic |
| **Iterator Pattern** | Used in `cancelToken()` for safe queue modification |

---

## 🔮 Future Enhancements

- [ ] GUI using JavaFX or Swing
- [ ] Hashed password authentication (BCrypt)
- [ ] Load queue from DB on startup (crash recovery)
- [ ] REST API using Spring Boot
- [ ] Real-time dashboard with statistics
- [ ] Mobile/web frontend integration

---

## 👨‍💻 Author

**[Your Name]**  
[Your College / Institution]  
[Your Email or LinkedIn]

---

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
