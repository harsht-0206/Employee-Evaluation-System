# PerformanceHub — Employee Performance Management System

A small Java web app for a college project. It demonstrates an HR/Admin workspace and an employee workspace for evaluations, goals, feedback, progress reports, and team roles.

## What it includes

- Role-based login for employees, HR, and admins.
- Manager evaluation records using a 1–5 score and a review period.
- Goal creation for an employee or personal goals, target dates, and employee completion tracking.
- Written manager feedback with a 1–5 rating; employees see their own feedback history.
- Dashboard summaries, performance charts, and detailed score tables for self-assessment and team review.
- Team member and role listing. Admin accounts can change account roles.
- H2 database saved locally in `data/`; sample users and records load on first run.
- Java interfaces, classes, enums, validation checks, collections/streams, and JDBC-backed persistence through Spring Data JPA.

## Requirements

- Java 17 or later
- Maven 3.6 or later
- A browser

## Run it

1. Open a terminal in the folder containing this README.
2. Start the app:

   ```bash
   mvn spring-boot:run
   ```

3. Visit [http://localhost:8080](http://localhost:8080).

To create a runnable jar, use `mvn clean package`, then `java -jar target/employee-performance-system-1.0.0.jar`.

## Demo sign-ins

| Role | Username | Password |
| --- | --- | --- |
| Admin | `admin` | `admin123` |
| HR | `hr` | `hr123` |
| Employee | `employee` | `emp123` |
| Employee | `employee2` | `emp123` |

These are demo-only accounts. The sample app uses simple session login and stores demo passwords as plain text so the project stays easy to understand. Do not use it for real employee data; a real system needs password hashing, Spring Security, access-control checks on every record, CSRF protection, HTTPS, audit logging, and privacy safeguards.

## Project structure

```text
src/main/java/edu/college/performance/
  PerformanceApplication.java  Spring Boot entry point
  Model.java                   User, Goal, Feedback, Evaluation, Role
  Repositories.java            database repository interfaces
  DemoData.java                first-run sample records
  WebController.java           login, dashboard, and form actions
src/main/resources/
  application.properties       H2 and server settings
  templates/login.html         sign-in screen
  templates/dashboard.html     role-aware dashboard
  static/style.css             responsive styling
```

## Technology choices

- **Java 17 + Spring Boot:** application and web server.
- **Spring MVC + Thymeleaf:** browser routes, forms, and server-rendered pages.
- **Spring Data JPA + H2:** database connectivity and persistent demo data.
- **Maven:** dependency management and build.

H2 console (for local learning only): [http://localhost:8080/h2-console](http://localhost:8080/h2-console), JDBC URL `jdbc:h2:file:./data/performancehub`, user `sa`, blank password.

## Rubric mapping

| Rubric area | Where to discuss it |
| --- | --- |
| Problem understanding and solution design | Role-specific features in this README and `PRESENTATION.md` |
| Core Java concepts | `Model.java`, `WebController.java`, and the repository interfaces |
| Database integration / JDBC | Repository interfaces and H2 configuration; Spring Data JPA performs JDBC persistence |
| Servlets and web integration | Spring MVC controllers, routes, forms, and Thymeleaf views |
| OOP, collections, generics, exceptions, threads | See the notes below; explain accurately what the demo does and does not implement |

This is a compact web-project starter. The Java Web rubric is the closer fit. It uses inheritance through JPA/Spring framework classes and generic repository interfaces, and Java collections/streams for dashboard summaries. It does not include custom multithreading/synchronization or custom exception-handling demonstrations; those are GUI rubric items and should not be claimed as implemented.

## GitHub submission

Create a public repository on GitHub, then from this project folder run:

```bash
git init
git add .
git commit -m "Build PerformanceHub Java web project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/employee-performance-system.git
git push -u origin main
```

Replace `YOUR-USERNAME` with your own GitHub username. Check the repository page in a private/incognito browser window to confirm the reviewer can access it. This workspace does not publish to GitHub; you must create the repository under your account and push it.
