
package view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import modle.Question;
import modle.Quiz;
import modle.Result;

public class QuizView {
    private final Scanner scanner = new Scanner(System.in);

    public List<String> getStudentAnswers(Quiz quiz) {

        List<String> answers = new ArrayList<>();

        for (Question q : quiz.getQuestions()) {

            System.out.println(q.getQuestionText());
            System.out.println("A) " + q.getOptionA());
            System.out.println("B) " + q.getOptionB());
            System.out.println("C) " + q.getOptionC());
            System.out.println("D) " + q.getOptionD());

            System.out.print("Your Answer: ");
            String answer = scanner.nextLine();
            answers.add(answer);
        }

        return answers;
    }

     public void showResult(Result result) {
        System.out.println("Your Score: " + result.getScore());
    }

    
   
}
