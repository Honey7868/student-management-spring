# Student Management System

A console-based Student Management System developed using Java, Spring Framework, Spring JDBC, and MySQL.

The application supports student CRUD operations, searching, sorting, pagination, statistics, CSV import/export, and input validation.

## Technologies Used

- Java 11
- Spring Framework
- Spring JDBC
- MySQL 8.0
- Maven
- SLF4J Logging
- Visual Studio Code

## Features

- Add new students
- View all students
- Search students by ID
- Search students by name
- Update student details
- Delete student records
- Sort students by ID or name
- Paginate student records
- View student statistics
- Export students to CSV
- Import students from CSV
- Prevent duplicate email registration
- Validate user input
- Handle database errors
- Log application operations

## Project Structure

```text
student-management-spring/
├── src/main/java/com/training/student/
│   ├── config/
│   │   └── AppConfig.java
│   ├── model/
│   │   └── Student.java
│   ├── repository/
│   │   ├── StudentRepository.java
│   │   └── StudentRepositoryImpl.java
│   ├── service/
│   │   ├── StudentService.java
│   │   └── StudentServiceImpl.java
│   └── StudentManagementApplication.java
├── pom.xml
├── .gitignore
└── README.md
```

## Database Setup

Create the MySQL database:

```sql
CREATE DATABASE IF NOT EXISTS student_management;

USE student_management;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE
);
```

## Database Configuration

The application reads database credentials from environment variables.

In PowerShell:

```powershell
$env:DB_USERNAME = "root"
$env:DB_PASSWORD = "your_mysql_password"
```

Replace the example password with your local MySQL password.

Do not commit database passwords to GitHub.

## How to Run

Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/student-management-spring.git
```

Navigate into the project:

```bash
cd student-management-spring
```

Compile:

```bash
mvn clean compile
```

Run from PowerShell:

```powershell
mvn exec:java "-Dexec.mainClass=com.training.student.StudentManagementApplication"
```

## Application Menu

```text
===== STUDENT MANAGEMENT SYSTEM =====
1. Add Student
2. View All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Search Student by Name
7. Sort Students
8. View Students with Pagination
9. Student Statistics
10. Export Students to CSV
11. Import Students from CSV
12. Exit
```

## Future Improvements

- Build a REST API using Spring Boot
- Add a web-based frontend
- Implement automated unit tests
- Add authentication and authorization
- Deploy the application

## Author

Developed as a Java and Spring Framework learning project.