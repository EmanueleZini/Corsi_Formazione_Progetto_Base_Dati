# Training Management System

Database project for managing training courses, companies, instructors, and enrollments.

## 📋 Project Overview

This project implements a complete relational database system for a training management platform, including:

- **Course Management**: Catalog courses and personalized courses
- **Company Management**: Provider and client companies
- **Class Scheduling**: Class formation and enrollment tracking
- **Instructor Assignment**: Instructor scheduling and workload management
- **Business Operations**: 15+ complex queries for reporting and analytics

## 🗄️ Database Schema

The database consists of **9 normalized tables**:

- `AZIENDA_FRUITRICE` - Client companies
- `AZIENDA_EROGATRICE` - Training provider companies
- `CORSO` - Course information
- `CORSO_PERSONALIZZATO` - Custom courses
- `CORSO_A_CATALOGO` - Catalog courses
- `CLASSE` - Class instances
- `DOCENTE` - Instructors
- `ISCRIZIONE` - Company enrollments
- `ASSEGNAZIONE` - Instructor assignments

### Entity-Relationship Diagram
```
AZIENDA_EROGATRICE ──┐
                     │
                     ├─── CLASSE ───┬─── ISCRIZIONE ─── AZIENDA_FRUITRICE
                     │              │
CORSO ───┬───────────┘              └─── ASSEGNAZIONE ─── DOCENTE
         │
         ├─── CORSO_A_CATALOGO
         │
         └─── CORSO_PERSONALIZZATO
```

## 🛠️ Technologies Used

- **Database**: MySQL 8.0
- **Language**: Java 8
- **JDBC**: MySQL Connector/J 8.0.33
- **Architecture**: DAO Pattern, Service Layer
- **Build Tool**: Maven (optional)

## 📦 Project Structure
```
Corsi_Formazione_Progetto_Base_Dati/
├── src/
│   ├── corsiFormazioneDAO/    # Data Access Objects
│   ├── db/                    # Database connection
│   ├── model/                 # Entity classes
│   ├── service/               # Business logic
│   └── ui/                    # Main application
├── database/
│   └── schema.sql             # Database creation script
├── .gitignore
├── pom.xml                    # Maven configuration (if using Maven)
└── README.md
```

## 🚀 Setup Instructions

### Prerequisites

- **Java JDK 8** or higher
- **MySQL 8.0** or higher
- **Maven** (optional, for dependency management)

### Installation

1. **Clone the repository**
```bash
   git clone https://github.com/EmanueleZini/Corsi_Formazione_Progetto_Base_Dati.git
   cd Corsi_Formazione_Progetto_Base_Dati
```

2. **Create the database**
```bash
   mysql -u root -p < database/schema.sql
```

3. **Configure database connection**
   
   Edit `src/db/DBConnection.java` with your credentials:
```java
   String url = "jdbc:mysql://localhost:3306/corsi_formazione";
   String username = "root";
   String password = "YOUR_PASSWORD";
```

4. **Download MySQL Connector** (if not using Maven)
   
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Place `mysql-connector-java-8.0.33.jar` in project classpath

### Running the Application

**Option 1 - Using Maven:**
```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="ui.Main"
```

**Option 2 - Command Line:**
```bash
# Compile
javac -cp "path/to/mysql-connector.jar" -d bin src/**/*.java

# Run
java -cp "bin;path/to/mysql-connector.jar" ui.Main
```

**Option 3 - IDE:**
- Import project into Eclipse/IntelliJ/VS Code
- Add MySQL Connector to build path
- Run `ui.Main.java`

## 📊 Features

The application implements 15 business operations:

1. **Course Registration** - Register new catalog courses
2. **Company Enrollment** - Enroll companies in classes
3. **Custom Course Requests** - Create personalized training courses
4. **Instructor Assignment** - Assign instructors to classes
5. **Instructor Modification** - Change instructor assignments
6. **Provider Course Listing** - List courses by provider company
7. **Available Providers** - Find providers not engaged in custom courses
8. **Assignment Verification** - Check instructor availability
9. **Idle Instructors** - Find instructors not currently assigned
10. **Student Count** - Count total students per catalog course
11. **Most Active Instructor** - Find instructor with most assignments
12. **Single-Class Courses** - List courses with max one class formed
13. **Provider Revenue** - Calculate total revenue per provider
14. **Class Revenue** - Calculate revenue per class
15. **Company Ranking** - Rank client companies by service usage

## 🏗️ Architecture

### Design Patterns

- **DAO Pattern**: Separation of data access logic
- **Singleton**: Database connection management
- **Service Layer**: Business logic encapsulation
- **MVC**: Clear separation of concerns

### Database Design

- **3rd Normal Form (3NF)** normalization
- **Referential Integrity** via foreign keys
- **Composite Primary Keys** for weak entities
- **Cascading Deletes** for data consistency





