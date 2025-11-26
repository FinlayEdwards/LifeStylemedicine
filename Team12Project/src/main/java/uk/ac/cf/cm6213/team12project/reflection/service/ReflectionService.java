package uk.ac.cf.cm6213.team12project.reflection.service;

import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;
import uk.ac.cf.cm6213.team12project.reflection.repo.ReflectionRepo;
import org.springframework.stereotype.Service;

@Service
public class ReflectionService {

    private final ReflectionRepo reflectionRepo;

    public ReflectionService(ReflectionRepo reflectionRepo) {
        this.reflectionRepo = reflectionRepo;
    }

    public ReflectionInst saveReflection(Long userId, int weekNumber, String content) {
        ReflectionInst reflection = new ReflectionInst(userId, weekNumber, content);
        return reflectionRepo.save(reflection);
    }
}

