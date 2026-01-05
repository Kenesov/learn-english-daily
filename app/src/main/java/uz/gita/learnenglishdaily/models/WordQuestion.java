package uz.gita.learnenglishdaily.models;

import java.util.List;

public class WordQuestion {
    private List<String> words;
    private String correctSentence;

    public WordQuestion() {
    }

    public WordQuestion(List<String> words, String correctSentence) {
        this.words = words;
        this.correctSentence = correctSentence;
    }

    public List<String> getWords() {
        return words;
    }

    public void setWords(List<String> words) {
        this.words = words;
    }

    public String getCorrectSentence() {
        return correctSentence;
    }

    public void setCorrectSentence(String correctSentence) {
        this.correctSentence = correctSentence;
    }

    public boolean isCorrect(String answer) {
        return correctSentence != null && correctSentence.equalsIgnoreCase(answer.trim());
    }
}
