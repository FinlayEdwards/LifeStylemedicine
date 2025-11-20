package uk.ac.cf.cm6213.team12project.reflection.controller;

import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    private final ReflectionService reflectionService;

    public HomeController(ReflectionService reflectionService) {
        this.reflectionService = reflectionService;
    }

    @GetMapping("/")
    public String home() {
        return "home-page";  // returns home.html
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

