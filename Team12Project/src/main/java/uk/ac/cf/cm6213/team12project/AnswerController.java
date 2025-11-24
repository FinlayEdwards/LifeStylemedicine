package uk.ac.cf.cm6213.team12project;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/answers")
public class AnswerController {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;

    public AnswerController(AnswerRepository answerRepository, QuestionRepository questionRepository) {
        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
    }

    @PostMapping
    public Answer submit(@RequestBody Long questionId, @RequestParam String response) {
        Question question = questionRepository.findById(questionId).orElseThrow();
        Answer newAnswer = new Answer(question, response, new java.util.Date());
        return answerRepository.save(newAnswer);
    }

    @GetMapping
    public List<Answer> getAll() {
        return answerRepository.findAll();
    }

    @GetMapping("/{id}")
    public Answer getById(@PathVariable Long id) {
        return answerRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        answerRepository.deleteById(id);
    }
}