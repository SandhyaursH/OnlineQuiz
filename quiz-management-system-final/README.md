# Quiz Management System (Spring Boot + Thymeleaf + MySQL)

## Quick start

1. Make sure you have Java 17+ and Maven installed.
2. Create a MySQL database and user (example):
```sql
CREATE DATABASE quizdb;
CREATE USER 'quizuser'@'localhost' IDENTIFIED BY 'quizpass';
GRANT ALL PRIVILEGES ON quizdb.* TO 'quizuser'@'localhost';
FLUSH PRIVILEGES;
```
3. Update `src/main/resources/application.properties` if your DB credentials differ.
4. In the project folder, run:
```bash
mvn spring-boot:run
```
5. Open `http://localhost:8080` in your browser.
6. Admin panel: `http://localhost:8080/admin` — create quizzes and add questions.

This starter project is designed to run in IntelliJ IDEA Community Edition.
