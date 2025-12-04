package uk.ac.cf.cm6213.team12project.taskGeneration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserRepository;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserService;
import uk.ac.cf.cm6213.team12project.emailReminder.emailService;

@Controller
public class taskController {

    @Autowired
    private emailService emailService;

    private final taskGenService taskGenService;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;

    public taskController(taskGenService taskGenService) {
        this.taskGenService = taskGenService;
    }

    @GetMapping("/generateTasks")
    public String generateTasks() {
        taskGenService.setTasks();
        return "redirect:/";
    }
}
