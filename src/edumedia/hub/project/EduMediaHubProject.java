
package edumedia.hub.project;

import controller.QuizController;
import modle.Question;
import modle.Quiz;
import modle.Result;
import view.QuizView;


public class EduMediaHubProject {

  
    public static void main(String[] args) {
        // Model
        Quiz quiz = new Quiz(1, "Java Basics");

        quiz.addQuestion(new Question(1,
                "What is JVM?",
                "Java Virtual Machine",
                "Java Variable Method",
                "Joint Virtual Model",
                "None",
                "Java Virtual Machine"));

        // Controller
        QuizController controller = new QuizController(quiz);

        // View
        QuizView view = new QuizView();

        // Flow
        var answers = view.getStudentAnswers(quiz);

        Result result = controller.submitQuiz(1, 101, answers);

        view.showResult(result);
    }
    
}
