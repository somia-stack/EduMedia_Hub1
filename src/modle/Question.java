
package modle;

public class Question {
    private final int questionID;
    private String questionText;
    private final String optionA;
    private final String optionB;
    private final String optionC;
    private final String optionD;
    private final String correctAnswer;

    public Question(int questionID, String questionText,
                    String optionA, String optionB,
                    String optionC, String optionD,
                    String correctAnswer) {

        this.questionID = questionID;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
    }
    
     public int getQuestionID() {
        return questionID;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }
    
     public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

   
    public boolean checkAnswer(String selectedAnswer) {
    return correctAnswer.equalsIgnoreCase(selectedAnswer);
}
}
