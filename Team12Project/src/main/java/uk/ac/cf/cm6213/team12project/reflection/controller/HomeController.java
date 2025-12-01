package uk.ac.cf.cm6213.team12project.reflection.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserEntity;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserService;
import uk.ac.cf.cm6213.team12project.taskGeneration.task;
import uk.ac.cf.cm6213.team12project.taskGeneration.taskRepository;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionService;

import java.util.*;

@Controller
public class HomeController {

    private final taskRepository taskRepo;
    private final ReflectionService reflectionService;
    private final UserService userService;

    public HomeController(taskRepository taskRepo, ReflectionService reflectionService, UserService userService) {
        this.taskRepo = taskRepo;
        this.reflectionService = reflectionService;
        this.userService = userService;
    }

    @GetMapping("/")
    public String home(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserEntity user = userService.findByUsername(auth.getName());

//        List<task> allGoals = taskRepo.findAllByUserId(user.getId());
//
//        List<task> dailyGoals =
//                allGoals.stream().filter(t -> t.getFrequency().name().equals("Daily")).toList();
//
//        List<task> weeklyGoals =
//                allGoals.stream().filter(t -> t.getFrequency().name().equals("Weekly") && !t.getCompleted()).toList();
//
//        List<task> completedWeeklyGoals =
//                allGoals.stream().filter(t -> t.getFrequency().name().equals("Weekly") && t.getCompleted()).toList();
//
//        model.addAttribute("dailyGoals", dailyGoals);
//        model.addAttribute("weeklyGoals", weeklyGoals);
//        model.addAttribute("completedWeeklyGoals", completedWeeklyGoals);

        return "home-page";
    }


    @GetMapping("/api/reflections/task/{taskId}")
    @ResponseBody
    public Map<String, Object> getReflection(@PathVariable Long taskId) {

        Map<String, Object> response = new HashMap<>();

//        reflectionService.getReflectionByTask(taskId).ifPresentOrElse(
//                r -> {
//                    response.put("exists", true);
//                    response.put("content", r.getContent());
//                },
//                () -> response.put("exists", false)
//        );

        return response;
    }

    @PatchMapping("/api/tasks/{taskId}/complete")
    @ResponseBody
    public Map<String, Object> markTaskCompleted(@PathVariable Long taskId) {
        task taskObj = taskRepo.findById(taskId).orElse(null);

        Map<String, Object> response = new HashMap<>();

        if (taskObj == null) {
            response.put("success", false);
            response.put("message", "Task not found");
            return response;
        }

//        taskObj.setCompleted(true);
        taskRepo.save(taskObj);

        response.put("success", true);
        response.put("taskId", taskId);
        return response;
    }


    @PostMapping("/api/reflections/save")
    @ResponseBody
    public Map<String, Object> saveReflection(@RequestBody ReflectionRequest req) {

        ReflectionInst reflection = reflectionService.saveReflection(
                req.userId(),
                req.taskId(),
                req.content()
        );

        taskRepo.findById(req.taskId()).ifPresent(task -> {
//            task.setCompleted(true);
            taskRepo.save(task);
        });

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("taskId", req.taskId());
        return response;
    }

    public record ReflectionRequest(Long userId, Long taskId, String content) {}
}
