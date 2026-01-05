package uz.gita.learnenglishdaily.models;


public class FillQuestion {
    private String sentence;
    private String correctAnswer;

    public FillQuestion() {
    }

    public FillQuestion(String sentence, String correctAnswer) {
        this.sentence = sentence;
        this.correctAnswer = correctAnswer;
    }

    public String getSentence() {
        return sentence;
    }

    public void setSentence(String sentence) {
        this.sentence = sentence;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public boolean isCorrect(String answer) {
        return correctAnswer != null && correctAnswer.equalsIgnoreCase(answer.trim());
    }
}
