
package modle;
import java.util.ArrayList;
import java.util.List;

public class Quiz {
     private final int quizID;
    private final String title;
    private final List<Question> questions;
    
    //constructor
    public Quiz(int quizID, String title) {
        this.quizID = quizID;
        this.title = title;
        this.questions = new ArrayList<>();}
    
     public void addQuestion(Question question) {
        questions.add(question);
    }
     
      public int calculateScore(List<String> studentAnswers) {

        int score = 0;

        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).checkAnswer(studentAnswers.get(i))) {
                score++;
            }
        }

        return score;
    }
      
      public int getQuizID() {
        return quizID;
    }

    public String getTitle() {
        return title;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    
}
