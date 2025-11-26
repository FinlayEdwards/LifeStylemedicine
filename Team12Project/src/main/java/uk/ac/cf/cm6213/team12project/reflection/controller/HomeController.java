package uk.ac.cf.cm6213.team12project.reflection.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import uk.ac.cf.cm6213.team12project.LoginAndRegistration.Impl.UserServiceImpl;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserEntity;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserService;
import uk.ac.cf.cm6213.team12project.personalTask.task;
import uk.ac.cf.cm6213.team12project.personalTask.taskRepository;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionService;

import java.time.LocalDate;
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
        String username = auth.getName();

        UserEntity user = userService.findByUsername(username);

        List<task> goals = taskRepo.findAllByUserId(user.getId());
        model.addAttribute("goals", goals);

        return "home-page";
    }

    @GetMapping("/api/reflections/task/{taskId}")
    @ResponseBody
    public Map<String, Object> getReflection(@PathVariable Long taskId) {

        Map<String, Object> response = new HashMap<>();

        reflectionService.getReflectionByTask(taskId).ifPresentOrElse(
                r -> {
                    response.put("exists", true);
                    response.put("content", r.getContent());
                },
                () -> response.put("exists", false)
        );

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

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("reflectionId", reflection.getId());
        response.put("taskId", req.taskId());

        return response;
    }


    public record ReflectionRequest(Long userId, Long taskId, String content) {}
}
