package uk.ac.cf.cm6213.team12project.goalroadmap;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

@Service
public class tempTaskService {

    private final tempTaskRepo repo;

    // Only used for simulated "today" when testing next/previous day
    private int dateOffset = 0;

    public tempTaskService(tempTaskRepo repo) {
        this.repo = repo;
    }

    // ----- Simulated date helpers -----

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

    public List<tempTaskInst> getTasksForUser(Long userId) {
        return repo.findByUserIdOrderByTaskDate(userId);
    }


    // ----- Tasks access -----

    public List<tempTaskInst> getAllTasks() {
        return repo.findAll()
                .stream()
                .sorted(Comparator.comparing(tempTaskInst::getTaskDate))
                .toList();
    }

    public void updateTaskStatus(Long taskId, String status) {
        tempTaskInst task = repo.findById(taskId).orElseThrow();
        task.setStatus(status);
        repo.save(task);
    }

    public void updateExpiredTasks() {
        LocalDate today = getCurrentSimulatedDate();

        List<tempTaskInst> tasks = repo.findAll();

        for (tempTaskInst task : tasks) {

            // Skip tasks that are in the future
            if (task.getTaskDate().isAfter(today)) {
                continue;
            }

            // If the day has passed and the task was never completed,
            // set it to "incomplete"
            if (task.getStatus().equalsIgnoreCase("pending") &&
                    task.getTaskDate().isBefore(today)) {

                task.setStatus("incomplete");
                repo.save(task);
            }
        }
    }

}
