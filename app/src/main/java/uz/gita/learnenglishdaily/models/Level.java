package uz.gita.learnenglishdaily.models;


import java.util.List;

public class Level {
    private int levelNumber;
    private List<Question> questions;
    private List<WordQuestion> wordQuestions;
    private List<FillQuestion> fillQuestions;

    public Level() {
    }

    public Level(int levelNumber, List<Question> questions, List<WordQuestion> wordQuestions, List<FillQuestion> fillQuestions) {
        this.levelNumber = levelNumber;
        this.questions = questions;
        this.wordQuestions = wordQuestions;
        this.fillQuestions = fillQuestions;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    public List<WordQuestion> getWordQuestions() {
        return wordQuestions;
    }

    public void setWordQuestions(List<WordQuestion> wordQuestions) {
        this.wordQuestions = wordQuestions;
    }

    public List<FillQuestion> getFillQuestions() {
        return fillQuestions;
    }

    public void setFillQuestions(List<FillQuestion> fillQuestions) {
        this.fillQuestions = fillQuestions;
    }
}
