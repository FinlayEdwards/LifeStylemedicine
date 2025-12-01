package uk.ac.cf.cm6213.team12project.taskGeneration;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserEntity;
import uk.ac.cf.cm6213.team12project.personalTask.Frequency;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Entity
@Table(name="tasks")
public class task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    private Long userId;
    private String taskTitle;
    private String taskDescription;
    private LocalDate taskDate;

    @Enumerated(EnumType.STRING)
    private taskStatus status = taskStatus.Pending;

    private Boolean locked = false;

    public task() {}
    public Long getTaskId() {
        return taskId;
    }

    public Long getUserId() {
        return userId;
    }
    public void setUser(Long userId) {
        this.userId = userId;
    }
    public String getTaskTitle() {
        return taskTitle;
    }
    public void setTaskTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }
    public String getTaskDescription() {
        return taskDescription;
    }
    public void setTaskDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }
    public LocalDate getTaskDate() {
        return taskDate;
    }
    public void setTaskDate(LocalDate taskDate) {
        this.taskDate = taskDate;
    }
    public taskStatus getStatus() {
        return status;
    }
    public void setStatus(taskStatus status) {
        this.status = status;
    }
    public Boolean getLocked() {
        return locked;
    }
    public void setLocked(Boolean locked) {
        this.locked = locked;
    }

    public void markAsCompleted() {
        if(!locked)
        {
            this.status = taskStatus.Completed;
            this.locked = true;
        }
    }

    public void markAsMissed() {
        if(!locked)
        {
            this.status = taskStatus.Missed;
            this.locked = true;
        }
    }

    public boolean isCompleted()
    {
        return status == taskStatus.Completed;
    }

    public boolean isMissed()
    {
        return status == taskStatus.Missed;
    }

}
