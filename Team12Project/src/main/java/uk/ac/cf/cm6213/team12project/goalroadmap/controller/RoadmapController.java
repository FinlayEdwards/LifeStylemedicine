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
import uk.ac.cf.cm6213.team12project.goalroadmap.tempTaskInst;
import uk.ac.cf.cm6213.team12project.goalroadmap.tempTaskService;

import java.util.*;

@Controller
public class RoadmapController {

    private final ReflectionService reflectionService;
    private final UserService userService;
    private final tempTaskService taskService;

    public RoadmapController(ReflectionService reflectionService, UserService userService, tempTaskService taskService) {
        this.reflectionService = reflectionService;
        this.userService = userService;
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String roadmap(Model model) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserEntity user = userService.findByUsername(auth.getName());

        List<tempTaskInst> tasks = taskService.getAllTasks()
                .stream()
                .sorted(Comparator.comparing(tempTaskInst::getTaskDate))
                .toList();

        List<List<tempTaskInst>> weeks = new ArrayList<>();
        for (int i = 0; i < tasks.size(); i += 7) {
            int end = Math.min(i + 7, tasks.size());
            weeks.add(tasks.subList(i, end));
        }

        model.addAttribute("weeks", weeks);
        model.addAttribute("userId", user.getId());
        model.addAttribute("dateOffset", taskService.getDateOffset());
        model.addAttribute("todayDate", taskService.getCurrentSimulatedDate()); 

        return "goal-roadmap";
    }

    @GetMapping("/api/reflections/task/{goalId}")
    @ResponseBody
    public Map<String, Object> getReflection(@PathVariable Long goalId) {
        Map<String, Object> response = new HashMap<>();

        reflectionService.getReflectionByTask(goalId).ifPresentOrElse(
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

        ReflectionInst reflection = reflectionService.saveOrUpdateReflection(
                req.userId(),
                req.goalId(),
                req.content()
        );

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("reflectionId", reflection.getId());
        return response;
    }

    @PostMapping("/api/tasks/{taskId}/status")
    @ResponseBody
    public Map<String, Object> updateTaskStatus(@PathVariable Long taskId, @RequestBody Map<String, String> body) {
        String status = body.get("status");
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


    public record ReflectionRequest(Long userId, Long goalId, String content) {}
}
