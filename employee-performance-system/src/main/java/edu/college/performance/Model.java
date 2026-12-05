package edu.college.performance;

import jakarta.persistence.*;
import java.time.LocalDate;

/** Simple JPA domain models for the project demo. */
public final class Model {
    private Model() {}

    public enum Role { EMPLOYEE, HR, ADMIN }

    @Entity @Table(name="app_users")
    public static class User {
        @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
        @Column(unique=true, nullable=false) public String username;
        @Column(nullable=false) public String password;
        @Column(nullable=false) public String fullName;
        @Enumerated(EnumType.STRING) @Column(nullable=false) public Role role;
        public String team;
        protected User() {}
        public User(String username, String password, String fullName, Role role, String team) {
            this.username=username; this.password=password; this.fullName=fullName; this.role=role; this.team=team;
        }
    }

    @Entity @Table(name="goals")
    public static class Goal {
        @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
        public Long ownerId; public String ownerName; public String description;
        public LocalDate targetDate; public boolean completed;
        protected Goal() {}
        public Goal(Long ownerId, String ownerName, String description, LocalDate targetDate) {
            this.ownerId=ownerId; this.ownerName=ownerName; this.description=description; this.targetDate=targetDate;
        }
    }

    @Entity @Table(name="feedback")
    public static class Feedback {
        @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
        public Long employeeId; public String employeeName; public String managerName;
        @Column(length=1200) public String comments; public int rating; public LocalDate createdOn;
        protected Feedback() {}
        public Feedback(Long employeeId, String employeeName, String managerName, String comments, int rating) {
            this.employeeId=employeeId; this.employeeName=employeeName; this.managerName=managerName;
            this.comments=comments; this.rating=rating; this.createdOn=LocalDate.now();
        }
    }

    @Entity @Table(name="evaluations")
    public static class Evaluation {
        @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
        public Long employeeId; public String employeeName; public String criterion;
        public int score; public String period; public LocalDate evaluatedOn;
        protected Evaluation() {}
        public Evaluation(Long employeeId, String employeeName, String criterion, int score, String period) {
            this.employeeId=employeeId; this.employeeName=employeeName; this.criterion=criterion;
            this.score=score; this.period=period; this.evaluatedOn=LocalDate.now();
        }
    }
}
