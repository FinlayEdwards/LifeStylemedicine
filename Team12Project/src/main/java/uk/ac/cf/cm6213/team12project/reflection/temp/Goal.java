package uk.ac.cf.cm6213.team12project.reflection.temp;

import java.time.LocalDate;

public class Goal {

    private Long id;
    private String title;
    private String description;
    private LocalDate startDate;
    private LocalDate dueDate;

    public Goal(Long id, String title, String description, LocalDate startDate, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.startDate = startDate;
        this.dueDate = dueDate;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getDueDate() { return dueDate; }
}
