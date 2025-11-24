package uk.ac.cf.cm6213.team12project.personalTask;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface taskRepository extends JpaRepository<task, Long> {
    Optional<task> findByTaskId(Long taskId);
    Optional<task> findByUserId(Integer userId);
    List<task> findAllByUserId(Integer userId);
}
