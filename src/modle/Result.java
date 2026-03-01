
package modle;
import java.time.LocalDate;

public class Result {
    private final int resultID;
    private final int studentID;
    private final int quizID;
    private final int score;
    private final LocalDate date;
    
    // Constructor
    public Result(int resultID, int studentID, int quizID, int score) {
        this.resultID = resultID;
        this.studentID = studentID;
        this.quizID = quizID;
        this.score = score;
        this.date = LocalDate.now();
    }
    
    // Display Result
    public void displayResult() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Quiz ID: " + quizID);
        System.out.println("Score: " + score);
        System.out.println("Date: " + date);
    }

    
    public int getResultID() {
        return resultID;
    }

    public int getStudentID() {
        return studentID;
    }

    public int getQuizID() {
        return quizID;
    }

    public int getScore() {
        return score;
    }

    public LocalDate getDate() {
        return date;
    }
}
