package uk.ac.cf.cm6213.team12project.reflection.service;

import org.springframework.stereotype.Service;
import uk.ac.cf.cm6213.team12project.reflection.repo.ReflectionRepo;

import java.util.Optional;

@Service
public class ReflectionService {

    private final ReflectionRepo reflectionRepo;

    public ReflectionService(ReflectionRepo reflectionRepo) {
        this.reflectionRepo = reflectionRepo;
    }

    public ReflectionInst saveReflection(Long userId, Long taskId, String content) {
        ReflectionInst reflection = new ReflectionInst(userId, taskId, content);
        return reflectionRepo.save(reflection);
    }

//    public Optional<ReflectionInst> getReflectionByTask(Long taskId) {
//        return reflectionRepo.findByTaskId(taskId);
//    }
}
