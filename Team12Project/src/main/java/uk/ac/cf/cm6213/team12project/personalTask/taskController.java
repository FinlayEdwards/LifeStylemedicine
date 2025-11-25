package uk.ac.cf.cm6213.team12project.personalTask;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import uk.ac.cf.cm6213.team12project.emailReminder.emailService;

import java.time.LocalDate;

@Controller
public class taskController {

    @Autowired
    private emailService emailService;

    private final taskService taskService;
    public taskController(taskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/createTaskForm")
    public String createTaskForm(Model model) {
        task newTask = new task();
        newTask.setFrequency(Frequency.Daily);
        model.addAttribute("task", newTask);
        model.addAttribute("tasks", taskService.getTasksByUserId(1));
        return "personal-task";
    }

    @PostMapping("/addTask")
    public String addTask(task task) {
        task.setUserId(1);
        task.setCreatedOn(LocalDate.now());
        task.setCompleted(false);
        taskService.addTask(task);

        String toEmail = "BhattU1@cardiff.ac.uk";
        String subject = "Task Reminder";
        String message = String.format("Thank you for registering new task and subscribing for email reminders. " +
                "You will receive %s reminders to ensure you complete your task:\n\n \"%s\".\n\n Best of luck!",
                task.getFrequency(), task.getGoal());

        if(task.getReminder()) {
            emailService.sendEmail(toEmail, subject, message);
        }

        return "redirect:/createTaskForm";
    }

    @PostMapping("/removeTask")
    public String removeTask(@RequestParam Long taskId) {
        taskService.removeTask(taskId);
        return "redirect:/createTaskForm";
    }
}
