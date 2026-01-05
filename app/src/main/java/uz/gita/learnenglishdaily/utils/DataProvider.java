package uz.gita.learnenglishdaily.utils;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import uz.gita.learnenglishdaily.models.FillQuestion;
import uz.gita.learnenglishdaily.models.Level;
import uz.gita.learnenglishdaily.models.Question;
import uz.gita.learnenglishdaily.models.WordQuestion;

public class DataProvider {

    public static Level getLevelData(int levelNumber) {
        List<Question> questions = getQuestions(levelNumber);
        List<WordQuestion> wordQuestions = getWordQuestions(levelNumber);
        List<FillQuestion> fillQuestions = getFillQuestions(levelNumber);

        return new Level(levelNumber, questions, wordQuestions, fillQuestions);
    }

    private static List<Question> getQuestions(int level) {
        List<Question> questions = new ArrayList<>();

        switch (level) {
            case 1: // Fruits
                questions.add(new Question("What is a fruit?",
                        Arrays.asList("Apple", "Car", "Book", "Chair"), "Apple"));
                questions.add(new Question("Which word is a color?",
                        Arrays.asList("Red", "Dog", "Run", "Happy"), "Red"));
                questions.add(new Question("Complete: I ___ happy.",
                        Arrays.asList("am", "is", "are", "be"), "am"));
                questions.add(new Question("Choose the animal:",
                        Arrays.asList("Cat", "Table", "Phone", "Pen"), "Cat"));
                questions.add(new Question("What is the opposite of 'hot'?",
                        Arrays.asList("Cold", "Warm", "Cool", "Freezing"), "Cold"));
                break;

            case 2: // Animals
                questions.add(new Question("He ___ to school every day.",
                        Arrays.asList("goes", "go", "going", "gone"), "goes"));
                questions.add(new Question("What is the plural of 'child'?",
                        Arrays.asList("Children", "Childs", "Childes", "Child"), "Children"));
                questions.add(new Question("I ___ a student.",
                        Arrays.asList("am", "is", "are", "be"), "am"));
                questions.add(new Question("She ___ her homework.",
                        Arrays.asList("does", "do", "doing", "did"), "does"));
                questions.add(new Question("We ___ English.",
                        Arrays.asList("learn", "learns", "learning", "learned"), "learn"));
                break;

            case 3: // Home
                questions.add(new Question("I have ___ apple.",
                        Arrays.asList("an", "a", "the", "some"), "an"));
                questions.add(new Question("___ is your name?",
                        Arrays.asList("What", "Who", "Where", "When"), "What"));
                questions.add(new Question("She ___ to music.",
                        Arrays.asList("listens", "listen", "listening", "listened"), "listens"));
                questions.add(new Question("They ___ playing.",
                        Arrays.asList("are", "is", "am", "be"), "are"));
                questions.add(new Question("My book is ___ the table.",
                        Arrays.asList("on", "in", "at", "to"), "on"));
                break;

            case 4: // Family
                questions.add(new Question("Who is your mother?",
                        Arrays.asList("Father", "Mother", "Sister", "Brother"), "Mother"));
                questions.add(new Question("My ___ is 10 years old.",
                        Arrays.asList("brother", "dog", "chair", "school"), "brother"));
                questions.add(new Question("They are ___ my cousins.",
                        Arrays.asList("brother", "father", "cousins", "teacher"), "cousins"));
                questions.add(new Question("She ___ my sister.",
                        Arrays.asList("is", "am", "are", "be"), "is"));
                questions.add(new Question("We ___ a happy family.",
                        Arrays.asList("have", "has", "had", "having"), "have"));
                break;

            case 5: // Colors
                questions.add(new Question("Which color is red?",
                        Arrays.asList("Red", "Green", "Blue", "Yellow"), "Red"));
                questions.add(new Question("What color is the sky?",
                        Arrays.asList("Blue", "Red", "Black", "Green"), "Blue"));
                questions.add(new Question("Complete: Roses are ___.",
                        Arrays.asList("Red", "Yellow", "Blue", "White"), "Red"));
                questions.add(new Question("Which color is a mix of blue and yellow?",
                        Arrays.asList("Green", "Orange", "Purple", "Pink"), "Green"));
                questions.add(new Question("Choose the correct color: Bananas are ___.",
                        Arrays.asList("Yellow", "Red", "Blue", "Purple"), "Yellow"));
                break;

            default:
                questions.add(new Question("Choose the correct answer:",
                        Arrays.asList("Option A", "Option B", "Option C", "Option D"), "Option A"));
                questions.add(new Question("Select the best choice:",
                        Arrays.asList("Choice 1", "Choice 2", "Choice 3", "Choice 4"), "Choice 1"));
                questions.add(new Question("What is correct?",
                        Arrays.asList("Answer 1", "Answer 2", "Answer 3", "Answer 4"), "Answer 1"));
                questions.add(new Question("Pick one:",
                        Arrays.asList("Item A", "Item B", "Item C", "Item D"), "Item A"));
                questions.add(new Question("Which one?",
                        Arrays.asList("This", "That", "These", "Those"), "This"));
                break;
        }

        return questions;
    }

    private static List<WordQuestion> getWordQuestions(int level) {
        List<WordQuestion> wordQuestions = new ArrayList<>();

        switch (level) {
            case 1:
                wordQuestions.add(new WordQuestion(Arrays.asList("am", "I", "happy"), "I am happy"));
                wordQuestions.add(new WordQuestion(Arrays.asList("is", "cat", "The", "big"), "The cat is big"));
                wordQuestions.add(new WordQuestion(Arrays.asList("like", "I", "apples"), "I like apples"));
                break;

            case 2:
                wordQuestions.add(new WordQuestion(Arrays.asList("to", "goes", "He", "school"), "He goes to school"));
                wordQuestions.add(new WordQuestion(Arrays.asList("reading", "She", "is", "a", "book"), "She is reading a book"));
                wordQuestions.add(new WordQuestion(Arrays.asList("play", "We", "soccer"), "We play soccer"));
                break;

            case 3:
                wordQuestions.add(new WordQuestion(Arrays.asList("I", "am", "reading", "a", "book"), "I am reading a book"));
                wordQuestions.add(new WordQuestion(Arrays.asList("The", "dog", "is", "big"), "The dog is big"));
                wordQuestions.add(new WordQuestion(Arrays.asList("We", "are", "happy"), "We are happy"));
                break;

            case 4:
                wordQuestions.add(new WordQuestion(Arrays.asList("This", "is", "my", "mother"), "This is my mother"));
                wordQuestions.add(new WordQuestion(Arrays.asList("I", "love", "my", "family"), "I love my family"));
                wordQuestions.add(new WordQuestion(Arrays.asList("He", "is", "my", "brother"), "He is my brother"));
                break;

            case 5:
                wordQuestions.add(new WordQuestion(Arrays.asList("The", "sky", "is", "blue"), "The sky is blue"));
                wordQuestions.add(new WordQuestion(Arrays.asList("I", "like", "red", "apples"), "I like red apples"));
                wordQuestions.add(new WordQuestion(Arrays.asList("Grass", "is", "green"), "Grass is green"));
                break;

            default:
                wordQuestions.add(new WordQuestion(Arrays.asList("This", "is", "sentence", "a"), "This is a sentence"));
                wordQuestions.add(new WordQuestion(Arrays.asList("I", "learning", "am", "English"), "I am learning English"));
                wordQuestions.add(new WordQuestion(Arrays.asList("fun", "is", "Learning"), "Learning is fun"));
                break;
        }

        return wordQuestions;
    }

    private static List<FillQuestion> getFillQuestions(int level) {
        List<FillQuestion> fillQuestions = new ArrayList<>();

        switch (level) {
            case 1:
                fillQuestions.add(new FillQuestion("I ___ a student.", "am"));
                fillQuestions.add(new FillQuestion("The cat ___ black.", "is"));
                fillQuestions.add(new FillQuestion("They ___ happy.", "are"));
                break;

            case 2:
                fillQuestions.add(new FillQuestion("She ___ to school.", "goes"));
                fillQuestions.add(new FillQuestion("We ___ English.", "learn"));
                fillQuestions.add(new FillQuestion("He ___ soccer.", "plays"));
                break;

            case 3:
                fillQuestions.add(new FillQuestion("I ___ happy.", "am"));
                fillQuestions.add(new FillQuestion("The book ___ on the table.", "is"));
                fillQuestions.add(new FillQuestion("They ___ playing.", "are"));
                break;

            case 4:
                fillQuestions.add(new FillQuestion("She ___ my sister.", "is"));
                fillQuestions.add(new FillQuestion("We ___ happy.", "are"));
                fillQuestions.add(new FillQuestion("They ___ my cousins.", "are"));
                break;

            case 5:
                fillQuestions.add(new FillQuestion("The apple is ___.", "red"));
                fillQuestions.add(new FillQuestion("The sun is ___.", "yellow"));
                fillQuestions.add(new FillQuestion("The sky is ___.", "blue"));
                break;

            default:
                fillQuestions.add(new FillQuestion("I ___ learning.", "am"));
                fillQuestions.add(new FillQuestion("This ___ easy.", "is"));
                fillQuestions.add(new FillQuestion("We ___ students.", "are"));
                break;
        }

        return fillQuestions;
    }

}
