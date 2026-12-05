package edu.college.performance;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDate;
import static edu.college.performance.Model.*;
import static edu.college.performance.Repositories.*;

@Configuration
public class DemoData {
    @Bean CommandLineRunner seed(Users users, Goals goals, Feedbacks feedbacks, Evaluations evaluations) {
        return args -> {
            if (users.count() > 0) return;
            User admin=users.save(new User("admin","admin123","Avery Morgan",Role.ADMIN,"People Operations"));
            User hr=users.save(new User("hr","hr123","Jordan Lee",Role.HR,"People Operations"));
            User employee=users.save(new User("employee","emp123","Taylor Kim",Role.EMPLOYEE,"Product"));
            users.save(new User("employee2","emp123","Riley Patel",Role.EMPLOYEE,"Product"));
            goals.save(new Goal(employee.id,employee.fullName,"Complete Java web application module",LocalDate.now().plusDays(24)));
            goals.save(new Goal(employee.id,employee.fullName,"Share weekly progress with the team",LocalDate.now().plusDays(10)));
            feedbacks.save(new Feedback(employee.id,employee.fullName,hr.fullName,"Strong collaboration and steady progress. Keep documenting your decisions.",4));
            evaluations.save(new Evaluation(employee.id,employee.fullName,"Overall performance",4,"Q2 2026"));
            evaluations.save(new Evaluation(employee.id,employee.fullName,"Overall performance",5,"Q3 2026"));
            evaluations.save(new Evaluation(employee.id,employee.fullName,"Overall performance",4,"Q4 2026"));
        };
    }
}
