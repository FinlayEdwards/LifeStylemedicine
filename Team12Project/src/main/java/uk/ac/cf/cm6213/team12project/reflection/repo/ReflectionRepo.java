package uk.ac.cf.cm6213.team12project.reflection.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.cf.cm6213.team12project.reflection.service.ReflectionInst;

public interface ReflectionRepo extends JpaRepository<ReflectionInst, Long> {

}

