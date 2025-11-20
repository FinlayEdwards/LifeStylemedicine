package uk.ac.cf.cm6213.team12project.reflection.service;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class ReflectionInst {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private int weekNumber;
    private LocalDate dateWritten;

    @Column(columnDefinition = "TEXT")
    private String content;

    public ReflectionInst() {}

    public ReflectionInst(Long userId, int weekNumber, String content) {
        this.userId = userId;
        this.weekNumber = weekNumber;
        this.content = content;
        this.dateWritten = LocalDate.now();
    }

    public Long getId() { return id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public int getWeekNumber() { return weekNumber; }
    public void setWeekNumber(int weekNumber) { this.weekNumber = weekNumber; }

    public LocalDate getDateWritten() { return dateWritten; }
    public void setDateWritten(LocalDate dateWritten) { this.dateWritten = dateWritten; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}

