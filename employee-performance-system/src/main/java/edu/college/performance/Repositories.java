package edu.college.performance;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import static edu.college.performance.Model.*;

/** Database access interfaces; Spring Data provides their JDBC-backed implementations. */
public final class Repositories {
    private Repositories() {}
    public interface Users extends JpaRepository<User,Long> { User findByUsername(String username); }
    public interface Goals extends JpaRepository<Goal,Long> { List<Goal> findByOwnerIdOrderByTargetDateAsc(Long ownerId); }
    public interface Feedbacks extends JpaRepository<Feedback,Long> { List<Feedback> findByEmployeeIdOrderByCreatedOnDesc(Long employeeId); }
    public interface Evaluations extends JpaRepository<Evaluation,Long> { List<Evaluation> findByEmployeeIdOrderByEvaluatedOnDesc(Long employeeId); }
}
