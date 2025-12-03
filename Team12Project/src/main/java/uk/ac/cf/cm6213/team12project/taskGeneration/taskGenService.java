package uk.ac.cf.cm6213.team12project.taskGeneration;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class taskGenService {

    private final Client aiClient;
    private static final String modelId = "gemini-2.5-flash";
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final taskRepository taskRepository;
    private int dateOffset = 0;

    public taskGenService(Client aiClient, taskRepository taskRepository) {
        this.aiClient = aiClient;
        this.taskRepository = taskRepository;
    }

    private String sanitizeJson(String text) {
        text = text.trim();

        if (text.startsWith("```")) {
            text = text.replaceAll("```json", "")
                    .replaceAll("```", "")
                    .trim();
        }

        int firstBrace = text.indexOf("{");
        int lastBrace = text.lastIndexOf("}");

        if (firstBrace != -1 && lastBrace != -1) {
            return text.substring(firstBrace, lastBrace + 1);
        }

        return text;
    }

    public List<generatedTask> generateTasks(String prompt) {

        GenerateContentResponse response = aiClient.models.generateContent(modelId, prompt, null);

        String text = response.text();
        text = sanitizeJson(text);

        try{
            JsonNode root = objectMapper.readTree(text);
            JsonNode tasksNode = root.get("tasks");

            List<generatedTask> generatedTasks = new ArrayList<>();
            if(tasksNode != null && tasksNode.isArray()){
                for (JsonNode taskNode : tasksNode){
                    generatedTask task = new generatedTask();
                    task.setTitle(taskNode.get("Title").asText());
                    task.setDescription(taskNode.get("Description").asText());
                    generatedTasks.add(task);
                }
            }
            return generatedTasks;
        }
        catch(IOException e)
        {
            throw new RuntimeException("Failed to parse response", e);
        }

    }

    private String buildPrompt(taskGenInfo userInfo) {

        String prompt = "You are a clinician who helps people with lifestyle changes and you have experience as a fitness coach. Create a progressive exercise only plan for a patient.\n" +
                "\n" +
                "Patient Info:\n" +
                "Gender = Male\n" +
                "Age = 19\n" +
                "BMI = 25\n" +
                "Health conditions = Asthma\n" +
                "Experience = Beginner\n" +
                "Goal = Run a marathon\n" +
                "Motivation = Want to run a marathon with friends\n" +
                "Confidence out of 10 = 3\n" +
                "Goal Category = Stamina\n" +
                "Plan duration in days = 42\n" +
                "\n" +
                "You are only allowed to set 1 main task per day.\n" +
                "\n" +
                "Return a JSON object with a \"tasks\" array, where each item has:\n" +
                "\n" +
                "Title - short name for the task\n" +
                "Description - short description of what the task is\n" +
                "\n" +
                "Only output valid JSON. No extra text.";

        return prompt;
    }

    @Transactional
    public void setTasks() {
        taskGenInfo userInfo = new taskGenInfo();

        String prompt = buildPrompt(userInfo);
        List<generatedTask> generatedTasks = generateTasks(prompt);

        List<task> tasks = generatedTasks.stream().map(dto -> {
            task task = new task();
            task.setUserId(1L);
            task.setTaskTitle(dto.getTitle());
            task.setTaskDescription(dto.getDescription());
            task.setTaskDate(LocalDate.now());
            task.setStatus(taskStatus.Pending);
            task.setLocked(false);
            return task;
        }).toList();
        taskRepository.saveAll(tasks);
    }

    public List<task> getTasksForUser(Long userId) {
     return taskRepository.findByUserIdOrderByTaskDateAsc(userId);
    }

    public int getDateOffset() {
        return dateOffset;
    }

    public LocalDate getCurrentSimulatedDate() {
        return LocalDate.now().plusDays(dateOffset);
    }

    public void nextDay() {
        dateOffset++;
        updateExpiredTasks();
    }

    public void previousDay() {
        dateOffset--;

    }

    public List<task> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(task::getTaskDate))
                .toList();
    }

    public void updateTaskStatus(Long taskId, taskStatus status) {
        task task = taskRepository.findById(taskId).orElseThrow();
        task.setStatus(status);
        taskRepository.save(task);
    }

    public void updateExpiredTasks() {
        LocalDate today = getCurrentSimulatedDate();

        List<task> tasks = taskRepository.findAll();

        for (task task : tasks) {

            // Skip tasks that are in the future
            if (task.getTaskDate().isAfter(today)) {
                continue;
            }

            // If the day has passed and the task was never completed,
            // set it to "incomplete"
            if ((task.getStatus() == taskStatus.Pending) &&
                    task.getTaskDate().isBefore(today)) {

                task.setStatus(taskStatus.Missed);
                taskRepository.save(task);
            }
        }
    }
}
