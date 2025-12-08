package uk.ac.cf.cm6213.team12project.riskprofile;

import org.springframework.stereotype.Service;
import uk.ac.cf.cm6213.team12project.questionnaire.Answer;
import uk.ac.cf.cm6213.team12project.questionnaire.AnswerRepository;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class RiskProfileServiceImpl implements RiskProfileService {

    private final AnswerRepository answerRepository;

    public RiskProfileServiceImpl(AnswerRepository answerRepository) {
        this.answerRepository = answerRepository;
    }

    @Override
    public RiskProfile getProfile() {

        List<Answer> answers = answerRepository.findAll(); // Gets all answers from the database.
                                                           // Need to be able to filter by user aswell (need user table)

        // maps each question id to the correct field in the risk profile
        String fruitVegServings      = getLatestResponseForQuestion(answers, 1L);
        String processedFoodsFreq    = getLatestResponseForQuestion(answers, 2L);
        String exerciseFrequency     = getLatestResponseForQuestion(answers, 3L);
        String limitedExercise       = getLatestResponseForQuestion(answers, 4L);
        String sleepHours            = getLatestResponseForQuestion(answers, 5L);
        String restedOnWaking        = getLatestResponseForQuestion(answers, 6L);
        String stressFrequency       = getLatestResponseForQuestion(answers, 7L);
        String relaxationPracticed   = getLatestResponseForQuestion(answers, 8L);
        String smokingStatus         = getLatestResponseForQuestion(answers, 9L);
        String alcoholUnitsPerWeek   = getLatestResponseForQuestion(answers, 10L);
        String feelSupported         = getLatestResponseForQuestion(answers, 11L);
        String feelLonely            = getLatestResponseForQuestion(answers, 12L);
        String lifestyleConfidence   = getLatestResponseForQuestion(answers, 13L);
        String readinessToChange     = getLatestResponseForQuestion(answers, 14L);

        String goal = "Improve sleep to 8 hours per night.";

        //name, address, email, phone still hardcoded for now
        return new RiskProfile(
                "Spencer Snowden",
                "123 Coronation Street",
                "theodorebagwell@gmail.com",
                "07123 456789",
                fruitVegServings,
                processedFoodsFreq,
                exerciseFrequency,
                limitedExercise,
                sleepHours,
                restedOnWaking,
                stressFrequency,
                relaxationPracticed,
                smokingStatus,
                alcoholUnitsPerWeek,
                feelSupported,
                feelLonely,
                lifestyleConfidence,
                goal

        );
    }

    private String getLatestResponseForQuestion(List<Answer> answers, Long questionId) {
        String latestResponse = "No response recorded";
        LocalDateTime latestDate = null;

        for (Answer answer : answers) {
            if (answer.getQuestionId() != null && answer.getQuestionId().equals(questionId)) {
                if (latestDate == null || answer.getSubmissionDate().isAfter(latestDate)){
                    latestDate = answer.getSubmissionDate();
                    latestResponse = answer.getResponse();
                }
            }
        }
    return latestResponse;
    }
}

