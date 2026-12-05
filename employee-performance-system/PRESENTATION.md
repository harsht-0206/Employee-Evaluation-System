# PerformanceHub — presentation outline

Use this outline to make a short 6-slide presentation. Replace the title slide's team/member and college details before submitting.

## 1. Title

**PerformanceHub: Employee Performance Management System**  
Java Web Project · Team/member names · College/course · Date

## 2. Problem and solution

- Performance information can be scattered across reviews, messages, and spreadsheets.
- Employees need a clear view of goals, feedback, and progress.
- Managers need one place to record evaluations and support team growth.
- PerformanceHub brings these tasks into role-specific dashboards.

## 3. Users and main features

| Employee | HR / Admin |
| --- | --- |
| Track scores and progress | Record employee evaluations |
| Review manager feedback | Set goals for employees |
| Create personal goals and mark them complete | Submit written feedback and ratings |
| View personal performance report | Review team charts, records, members, and roles |

## 4. System design and technology

**Browser → Spring MVC controller → Spring Data repository → H2 database**

- Java 17 and Spring Boot run the application.
- Spring MVC handles browser routes and form submissions.
- Thymeleaf renders the login and dashboard pages.
- Spring Data JPA repositories persist users, goals, feedback, and evaluations in H2.
- Maven manages libraries and the build.

## 5. Data and demonstration

- Main entities: User, Goal, Feedback, Evaluation.
- Sign in as `hr / hr123` to add a goal, evaluation, or feedback.
- Sign in as `employee / emp123` to view personal records and set/complete goals.
- Sign in as `admin / admin123` to review the team and update account roles.
- Sample data is loaded for the first run and saved to the local H2 database.

## 6. Results and next steps

- The app demonstrates the main manager and employee workflows using persistent data.
- Next steps: password hashing and Spring Security, stronger ownership checks, audit history, and additional report filters.
- Repository: add the public GitHub URL after pushing this project.

**Important:** This is a learning demo with sample accounts, not a production HR system. The app stores demo passwords as plain text and should not contain real employee information.
