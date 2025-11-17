package uk.ac.cf.cm6213.team12project.personalTask;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class taskController {

    @GetMapping("/createTask")
    public String createTask() {
        return "personal-task";
    }

    @PostMapping("/addGoal")
    public String addGoal() {
        return "personal-task";
    }
}
