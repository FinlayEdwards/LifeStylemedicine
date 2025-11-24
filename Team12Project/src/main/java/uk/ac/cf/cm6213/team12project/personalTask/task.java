package uk.ac.cf.cm6213.team12project.personalTask;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@Entity
@Table(name="tasks")
public class task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    private Integer userId;
    private String goal;
    private Integer confidence;

    @Enumerated(EnumType.STRING)
    private Frequency frequency;

    private Boolean reminder;
    private Boolean completed = false;
    private LocalDate createdOn;

    public task() {}
    public Long getTaskId() {
        return taskId;
    }
    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }
    public Integer getUserId() {
        return userId;
    }
    public void setUserId(Integer userId) {
        this.userId = userId;
    }
    public String getGoal() {
        return goal;
    }
    public void setGoal(String goal) {
        this.goal = goal;
    }
    public Integer getConfidence() {
        return confidence;
    }
    public void setConfidence(Integer confidence) {
        this.confidence = confidence;
    }
    public Frequency getFrequency() {
        return frequency;
    }
    public void setFrequency(Frequency frequency) {
        this.frequency = frequency;
    }
    public Boolean getReminder() {
        return reminder;
    }
    public void setReminder(Boolean reminder) {
        this.reminder = reminder;
    }
    public Boolean getCompleted() {return completed;}
    public void setCompleted(Boolean completed) {this.completed = completed;}
    public LocalDate getCreatedOn() {
        return createdOn;
    }
    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }
}
