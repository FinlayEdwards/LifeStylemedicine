package uk.ac.cf.cm6213.team12project;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "answers")
public class Answer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String response;
    private Date submissionDate;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    public Answer() {}

    public Answer(Question question, String response, Date submissionDate) {
        this.question = question;
        this.response = response;
        this.submissionDate = submissionDate;
    }

    public Long getId() { return id; }
    public Question getQuestion() { return question; }
    public String getResponse() { return response; }
    public Date getSubmissionDate() { return submissionDate; }

    public void setId(Long id) { this.id = id; }
    public void setQuestion(Question question) { this.question = question; }
    public void setResponse(String response) { this.response = response; }
    public void setSubmissionDate(Date submissionDate) { this.submissionDate = submissionDate; }
}