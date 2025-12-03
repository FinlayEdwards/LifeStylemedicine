package uk.ac.cf.cm6213.team12project.goalroadmap;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class tempTaskInst {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    private String taskStatus;

    private LocalDate taskDate;

    private String taskTitle;

    private Long userId;



    public Long getTaskId() { return taskId; }
    public String getStatus() { return taskStatus; }
    public LocalDate getTaskDate() { return taskDate; }
    public String getTaskDescription() { return taskTitle; }
    public Long getUserId() { return userId; }



    public void setStatus(String status) { this.taskStatus = status; }
    public void setTaskDate(LocalDate taskDate) { this.taskDate = taskDate; }
    public void setTaskDescription(String taskDescription) { this.taskTitle = taskDescription; }
    public void setUserId(Long userId) { this.userId = userId; }

}
