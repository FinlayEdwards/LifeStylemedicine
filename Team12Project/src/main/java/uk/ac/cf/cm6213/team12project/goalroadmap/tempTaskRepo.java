package uk.ac.cf.cm6213.team12project.goalroadmap;

import org.springframework.data.jpa.repository.JpaRepository;
import uk.ac.cf.cm6213.team12project.goalroadmap.tempTaskInst;

import java.time.LocalDate;
import java.util.List;

public interface tempTaskRepo extends JpaRepository<tempTaskInst, Long> {
    List<tempTaskInst> findByTaskDateBetween(LocalDate start, LocalDate end);
}
