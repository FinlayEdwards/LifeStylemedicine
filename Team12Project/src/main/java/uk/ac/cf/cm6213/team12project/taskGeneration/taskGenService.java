package uk.ac.cf.cm6213.team12project.taskGeneration;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class taskGenService {

    private final Client aiClient;
    private static final String modelId = "gemini-2.5-flash";
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final taskRepository taskRepository;

    public taskGenService(Client aiClient, taskRepository taskRepository) {
        this.aiClient = aiClient;
        this.taskRepository = taskRepository;
    }

    public List<generatedTask> generateTasks(String prompt) {

        GenerateContentResponse response = aiClient.models.generateContent(modelId, prompt, null);

        String text = response.text();

        try{
            JsonNode root = objectMapper.readTree(text);
            JsonNode tasksNode = root.get("tasks");

            List<generatedTask> generatedTasks = new ArrayList<>();
            if(tasksNode != null && tasksNode.isArray()){
                for (JsonNode taskNode : tasksNode){
                    generatedTask task = new generatedTask();
                    task.setTitle(taskNode.get("title").asText());
                    task.setDescription(taskNode.get("description").asText());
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
}
