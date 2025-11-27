package uk.ac.cf.cm6213.team12project.reflection.repo;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import uk.ac.cf.cm6213.team12project.personalTask.taskRepository;
import uk.ac.cf.cm6213.team12project.reflection.repo.ReflectionRepo;

@Component
public class StartupData{

    private final taskRepository taskRepo;
    private final ReflectionRepo reflectionRepo;

    public StartupData(taskRepository taskRepo, ReflectionRepo reflectionRepo) {
        this.taskRepo = taskRepo;
        this.reflectionRepo = reflectionRepo;
    }

    @PostConstruct
    @Transactional
    public void resetData() {

        reflectionRepo.deleteAll();

        var tasks = taskRepo.findAll();
        tasks.forEach(task -> task.setCompleted(false));
        taskRepo.saveAll(tasks);

        System.out.println("Data reset: All reflections deleted & task completion reset to false");
    }
}

