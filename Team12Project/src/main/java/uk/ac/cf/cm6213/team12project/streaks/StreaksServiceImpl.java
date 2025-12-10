package uk.ac.cf.cm6213.team12project.streaks;

import org.springframework.stereotype.Service;
import uk.ac.cf.cm6213.team12project.AiImplementation.taskGeneration.task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class StreaksServiceImpl implements StreaksService {

    @Override
    public int calculateCurrentStreak(List<task> tasks, LocalDate today) {
        if (tasks == null || tasks.isEmpty() || today == null) {
            return 0;
        }

        List<task> sortedTasks = new ArrayList<>(tasks);
        sortedTasks.sort(Comparator.comparing(task::getTaskDate));

        int streak = 0;

        for (task task : sortedTasks) {
            LocalDate date = task.getTaskDate();

            if (date.isAfter(today)) {
                break;
            }

            boolean isCompleted = task.isCompleted();

            if (isCompleted) {
                streak++;
            } else {
                streak = 0;       
            }
        }

        return streak;
    }
}
