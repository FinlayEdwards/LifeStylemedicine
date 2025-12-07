package uk.ac.cf.cm6213.team12project.goalroadmap.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserEntity;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserService;
import uk.ac.cf.cm6213.team12project.goalroadmap.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.goalroadmap.service.ReflectionService;
import uk.ac.cf.cm6213.team12project.AiImplementation.taskGeneration.task;
import uk.ac.cf.cm6213.team12project.AiImplementation.taskGeneration.taskGenService;
import uk.ac.cf.cm6213.team12project.AiImplementation.taskGeneration.taskStatus;

import java.util.*;

@Controller
public class RoadmapController {

    private final ReflectionService reflectionService;
    private final UserService userService;
    private final taskGenService taskService;

    public RoadmapController(
            ReflectionService reflectionService,
            UserService userService,
            taskGenService taskService
    ) {
        this.reflectionService = reflectionService;
        this.userService = userService;
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String roadmap(Model model) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserEntity user = userService.findByUsername(auth.getName());

        List<task> tasks = taskService.getTasksForUser(user.getId());

        List<List<task>> weeks = new ArrayList<>();
        for (int i = 0; i < tasks.size(); i += 7) {
            int end = Math.min(i + 7, tasks.size());
            weeks.add(tasks.subList(i, end));
        }

        model.addAttribute("weeks", weeks);
        model.addAttribute("userId", user.getId());
        model.addAttribute("todayDate", taskService.getCurrentSimulatedDate());
        model.addAttribute("dateOffset", taskService.getDateOffset());

        return "goal-roadmap";
    }


    @GetMapping("/api/reflections/task/{taskId}")
    @ResponseBody
    public Map<String, Object> getReflection(@PathVariable Long taskId) {

        Map<String, Object> response = new HashMap<>();

        reflectionService.getReflectionByTask(taskId).ifPresentOrElse(
                reflection -> {
                    response.put("exists", true);
                    response.put("content", reflection.getContent());
                },
                () -> response.put("exists", false)
        );

        return response;
    }


    @PostMapping("/api/reflections/save")
    @ResponseBody
    public Map<String, Object> saveReflection(@RequestBody ReflectionRequest req) {

        ReflectionInst reflection = reflectionService.saveOrUpdateReflection(
                req.userId(),
                req.taskId(),
                req.content()
        );

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("reflectionId", reflection.getId());
        return response;
    }


    @PostMapping("/api/tasks/{taskId}/status")
    @ResponseBody
    public Map<String, Object> updateTaskStatus(
            @PathVariable Long taskId,
            @RequestBody Map<String, String> body
    ) {
        taskStatus status = taskStatus.Completed;
        taskService.updateTaskStatus(taskId, status);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        return response;
    }


    @GetMapping("/test/next-day")
    @ResponseBody
    public String testNextDay() {
        taskService.nextDay();
        return "Moved forward one day. Current simulated date: " + taskService.getCurrentSimulatedDate();
    }

    @GetMapping("/test/previous-day")
    @ResponseBody
    public String testPreviousDay() {
        taskService.previousDay();
        return "Moved backward one day. Current simulated date: " + taskService.getCurrentSimulatedDate();
    }


    public record ReflectionRequest(Long userId, Long taskId, String content) {}

}
