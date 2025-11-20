package uk.ac.cf.cm6213.team12project.personalTask;

import org.springframework.stereotype.Service;

@Service
public class taskService {

    private final taskRepository taskRepository;
    public taskService(final taskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public task addTask(task task) {
        return taskRepository.save(task);
    }

    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}
