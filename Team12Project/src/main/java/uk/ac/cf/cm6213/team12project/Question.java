package uk.ac.cf.cm6213.team12project;

import jakarta.persistence.*;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String text;
    private String category;
    private String code;

    public Question() {}

    public Question(String code, String text, String category) {
        this.code = code;
        this.text = text;
        this.category = category;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getText() { return text; }
    public String getCategory() { return category; }

    public void setId(Long id) { this.id = id; }
    public void setText(String text) { this.text = text; }
    public void setCode(String code) { this.code = code; }
    public void setCategory(String category) { this.category = category; }
}