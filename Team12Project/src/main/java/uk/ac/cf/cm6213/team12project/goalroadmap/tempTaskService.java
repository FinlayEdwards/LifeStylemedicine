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
    }

    public void previousDay() {
        dateOffset--;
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
}
