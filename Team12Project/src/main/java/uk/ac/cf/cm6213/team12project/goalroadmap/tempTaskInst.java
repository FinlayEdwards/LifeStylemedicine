package uk.ac.cf.cm6213.team12project.goalroadmap;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class tempTaskInst {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    private String status;

    private LocalDate taskDate;

    private String taskDescription;



    public Long getTaskId() { return taskId; }
    public String getStatus() { return status; }
    public LocalDate getTaskDate() { return taskDate; }
    public String getTaskDescription() { return taskDescription; }



    public void setStatus(String status) { this.status = status; }
    public void setTaskDate(LocalDate taskDate) { this.taskDate = taskDate; }
    public void setTaskDescription(String taskDescription) { this.taskDescription = taskDescription; }

}
