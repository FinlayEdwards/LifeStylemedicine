package uk.ac.cf.cm6213.team12project.reflection.controller;

import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionService;
import uk.ac.cf.cm6213.team12project.reflection.temp.Goal;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {

    private final ReflectionService reflectionService;

    public HomeController(ReflectionService reflectionService) {
        this.reflectionService = reflectionService;
    }

    @GetMapping("/")
    public String home(Model model) {

        List<Goal> sampleGoals = List.of(
                new Goal(1L, "Walk 10,000 Steps Daily",
                        "Reach 10,000 steps every day this week.",
                        LocalDate.now().minusDays(2),
                        LocalDate.now().plusDays(5)),
                new Goal(2L, "Drink 2 Litres of Water",
                        "Stay hydrated by drinking enough water.",
                        LocalDate.now().minusDays(1),
                        LocalDate.now().plusDays(6)),
                new Goal(3L, "Eat Fruit and Veg",
                        "Eat your five a day",
                        LocalDate.now(),
                        LocalDate.now().plusDays(7))
        );

        model.addAttribute("goals", sampleGoals);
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

    public record ReflectionRequest(Long userId, int weekNumber, String content) {}
}
