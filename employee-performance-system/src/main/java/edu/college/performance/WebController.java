package edu.college.performance;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
import static edu.college.performance.Model.*;
import static edu.college.performance.Repositories.*;

@Controller
public class WebController {
    private final Users users; private final Goals goals; private final Feedbacks feedbacks; private final Evaluations evaluations;
    public WebController(Users users, Goals goals, Feedbacks feedbacks, Evaluations evaluations) {
        this.users=users; this.goals=goals; this.feedbacks=feedbacks; this.evaluations=evaluations;
    }
    @GetMapping({"/","/login"}) String login() { return "login"; }
    @PostMapping("/login") String authenticate(@RequestParam String username, @RequestParam String password,
             HttpSession session, RedirectAttributes flash) {
        User user=users.findByUsername(username.trim());
        if(user==null || !user.password.equals(password)) { flash.addFlashAttribute("error","Username or password is incorrect."); return "redirect:/login"; }
        session.setAttribute("userId",user.id); session.setAttribute("name",user.fullName); session.setAttribute("role",user.role.name());
        return "redirect:/dashboard";
    }
    @GetMapping("/logout") String logout(HttpSession session) { session.invalidate(); return "redirect:/login"; }
    @GetMapping("/dashboard") String dashboard(HttpSession session, ModelMap model) {
        User user=current(session); if(user==null) return "redirect:/login";
        model.addAttribute("user",user); model.addAttribute("employees",users.findAll().stream().filter(u->u.role==Role.EMPLOYEE).toList());
        model.addAttribute("goals",user.role==Role.EMPLOYEE?goals.findByOwnerIdOrderByTargetDateAsc(user.id):goals.findAll());
        model.addAttribute("feedback",user.role==Role.EMPLOYEE?feedbacks.findByEmployeeIdOrderByCreatedOnDesc(user.id):feedbacks.findAll());
        model.addAttribute("evaluations",user.role==Role.EMPLOYEE?evaluations.findByEmployeeIdOrderByEvaluatedOnDesc(user.id):evaluations.findAll());
        model.addAttribute("allUsers",users.findAll());
        model.addAttribute("average",user.role==Role.EMPLOYEE?average(evaluations.findByEmployeeIdOrderByEvaluatedOnDesc(user.id)):
             average(evaluations.findAll()));
        return "dashboard";
    }
    @PostMapping("/goals") String addGoal(@RequestParam String description, @RequestParam LocalDate targetDate,
             @RequestParam(required=false) Long employeeId, HttpSession session, RedirectAttributes flash) {
        User actor=current(session); if(actor==null) return "redirect:/login";
        User owner=actor.role==Role.EMPLOYEE?actor:users.findById(employeeId).orElse(actor);
        goals.save(new Goal(owner.id,owner.fullName,description.trim(),targetDate));
        flash.addFlashAttribute("success","Goal saved successfully."); return "redirect:/dashboard#goals";
    }
    @PostMapping("/feedback") String addFeedback(@RequestParam Long employeeId, @RequestParam String comments,
             @RequestParam int rating, HttpSession session, RedirectAttributes flash) {
        User actor=current(session); if(actor==null) return "redirect:/login";
        if(actor.role==Role.EMPLOYEE || rating<1 || rating>5) return "redirect:/dashboard";
        User employee=users.findById(employeeId).orElseThrow();
        feedbacks.save(new Feedback(employee.id,employee.fullName,actor.fullName,comments.trim(),rating));
        flash.addFlashAttribute("success","Feedback submitted successfully."); return "redirect:/dashboard#feedback";
    }
    @PostMapping("/evaluations") String addEvaluation(@RequestParam Long employeeId, @RequestParam String criterion,
             @RequestParam int score, @RequestParam String period, HttpSession session, RedirectAttributes flash) {
        User actor=current(session); if(actor==null) return "redirect:/login";
        if(actor.role==Role.EMPLOYEE || score<1 || score>5) return "redirect:/dashboard";
        User employee=users.findById(employeeId).orElseThrow();
        evaluations.save(new Evaluation(employee.id,employee.fullName,criterion.trim(),score,period.trim()));
        flash.addFlashAttribute("success","Performance evaluation recorded."); return "redirect:/dashboard#evaluations";
    }
    @PostMapping("/goals/{id}/complete") String completeGoal(@PathVariable Long id, HttpSession session, RedirectAttributes flash) {
        User actor=current(session); if(actor==null) return "redirect:/login";
        Goal goal=goals.findById(id).orElseThrow();
        if(actor.role!=Role.EMPLOYEE || goal.ownerId.equals(actor.id)) { goal.completed=true; goals.save(goal); flash.addFlashAttribute("success","Goal marked complete."); }
        return "redirect:/dashboard#goals";
    }
    @PostMapping("/team/role") String updateRole(@RequestParam Long userId, @RequestParam Role role,
             HttpSession session, RedirectAttributes flash) {
        User actor=current(session); if(actor==null) return "redirect:/login";
        if(actor.role!=Role.ADMIN) return "redirect:/dashboard";
        User member=users.findById(userId).orElseThrow(); member.role=role; users.save(member);
        flash.addFlashAttribute("success","Team role updated successfully."); return "redirect:/dashboard#team";
    }
    private User current(HttpSession session) { Object id=session.getAttribute("userId"); return id==null?null:users.findById((Long)id).orElse(null); }
    private double average(java.util.List<Evaluation> list) { return list.stream().mapToInt(e->e.score).average().orElse(0); }
}
