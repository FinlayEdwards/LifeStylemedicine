package uk.ac.cf.cm6213.team12project.reflection.controller;

import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionService;
import uk.ac.cf.cm6213.team12project.personalTask.taskRepository;
import uk.ac.cf.cm6213.team12project.personalTask.task;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {

    private final ReflectionService reflectionService;
    private final taskRepository taskRepository;

    public HomeController(ReflectionService reflectionService, taskRepository taskRepository) {
        this.reflectionService = reflectionService;
        this.taskRepository = taskRepository;
    }

    @GetMapping("/")
    public String home(Model model) {

        int hardCodedUserId = 1;

        // Load all goals for user 1
//        List<task> userTasks = taskRepository.findAllByUserId(hardCodedUserId);

//        List<GoalDTO> goals = userTasks.stream()
//                .map(t -> new GoalDTO(
//                        t.getTaskId(),
//                        t.getGoal(),
//                        "Confidence: " + t.getConfidence(),
//                        t.getCreatedOn(),
//                        t.getCreatedOn().plusDays(7)
//                ))
//                .toList();

//        model.addAttribute("goals", goals);

        return "home-page";
    }

    @PostMapping("/api/reflections/save")
    @ResponseBody
    public ResponseEntity<String> saveReflection(@RequestBody ReflectionRequest request) {

        ReflectionInst reflection = reflectionService.saveReflection(
                request.userId(),
                request.weekNumber(),
                request.content()
        );

        return ResponseEntity.ok("Reflection saved successfully!");
    }

    public record GoalDTO(
            Long id,
            String title,
            String description,
            LocalDate startDate,
            LocalDate dueDate
    ) {}

    public record ReflectionRequest(Long userId, int weekNumber, String content) {}
}
