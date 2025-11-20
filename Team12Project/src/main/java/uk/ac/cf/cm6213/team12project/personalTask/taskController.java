package uk.ac.cf.cm6213.team12project.personalTask;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
public class taskController {

    private final taskService taskService;
    public taskController(taskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/createTaskForm")
    public String createTaskForm(Model model) {
        model.addAttribute("task", new task());
        return "personal-task";
    }

    @PostMapping("/addTask")
    public String addTask(task task) {
        task.setCreatedOn(LocalDate.now());
        taskService.addTask(task);
        return "personal-task";
    }
}
