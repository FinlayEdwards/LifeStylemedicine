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
        return "Questionnaire";
    }

//    @GetMapping("/createTaskForm")
//    public String createTaskForm(Model model) {
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        String username = auth.getName();
//
//        UserEntity user = userService.findByUsername(username);
//
//        task newTask = new task();
//        newTask.setFrequency(Frequency.Daily);
//        model.addAttribute("task", newTask);
//        model.addAttribute("tasks", taskService.getTasksByUserId(user.getId()));
//        return "personal-task";
//    }

//    @PostMapping("/addTask")
//    public String addTask(@Valid @ModelAttribute("task") task task, BindingResult result, RedirectAttributes redirectAttributes) {
//
//        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
//        String username = auth.getName();
//        UserEntity user = userService.findByUsername(username);
//
//        try{
//            if (result.hasErrors()) {
//                redirectAttributes.addFlashAttribute("errorMessage", "There was an error creating your task! Please try again!");
//                return "redirect:/createTaskForm";
//            }
//
//            task.setUserId(user.getId());
//            task.setCreatedOn(LocalDate.now());
//            task.setCompleted(false);
//            taskService.addTask(task);
//
//            String toEmail = user.getEmail();
//            String subject = "Task Reminder";
//            String message = String.format("Thank you for registering new task and subscribing for email reminders. " +
//                    "You will receive %s reminders to ensure you complete your task:\n\n \"%s\".\n\n Best of luck!",
//                    task.getFrequency(), task.getGoal());
//
//            if(task.getReminder()) {
//                emailService.sendEmail(toEmail, subject, message);
//            }
//
//            redirectAttributes.addFlashAttribute("successMessage", "Successfully added task!");
//
//            return "redirect:/createTaskForm";
//
//        }catch(Exception e){
//            redirectAttributes.addFlashAttribute("errorMessage", "Error creating task:" + e.getMessage());
//            return "redirect:/createTaskForm";
//        }
//    }

//    @PostMapping("/removeTask")
//    public String removeTask(@RequestParam Long taskId) {
//        taskService.removeTask(taskId);
//        return "redirect:/createTaskForm";
//    }
}
