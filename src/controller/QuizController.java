
package controller;
import java.util.List;
import modle.Quiz;
import modle.Result;

public class QuizController {
     private final Quiz quiz;

    public QuizController(Quiz quiz) {
        this.quiz = quiz;
    }

    public Result submitQuiz(int resultID, int studentID, List<String> answers) {

        int score = quiz.calculateScore(answers);

        return new Result(resultID, studentID, quiz.getQuizID(), score);
    }
}
