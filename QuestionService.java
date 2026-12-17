import java.util.Scanner;

public class QuestionService {
    private final Question[] questions = new Question[5];
    private final String[] selections = new String[5];
    private final Scanner scanner = new Scanner(System.in);

    public QuestionService() {
        questions[0] = new Question(1, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[1] = new Question(2, "What is the largest planet in our solar system?", "Earth", "Jupiter", "Mars", "Saturn", "Jupiter");
        questions[2] = new Question(3, "Who wrote 'To Kill a Mockingbird'?", "Harper Lee", "Mark Twain", "Ernest Hemingway", "F. Scott Fitzgerald", "Harper Lee");
        questions[3] = new Question(4, "What is the chemical symbol for gold?", "Au", "Ag", "Fe", "Hg", "Au");
        questions[4] = new Question(5, "What is the smallest prime number?", "0", "1", "2", "3", "2");
    }

    public void displayQuestions() {
        for (Question q : questions) {
            System.out.println("Question ID: " + q.getid());
            System.out.println(q.getquestion());
            System.out.println("A. " + q.getopt1());
            System.out.println("B. " + q.getopt2());
            System.out.println("C. " + q.getopt3());
            System.out.println("D. " + q.getopt4());
            System.out.print("Your answer (A-D or the answer): ");
            selections[q.getid() - 1] = scanner.nextLine().trim();
            System.out.println();
        }
    }

    public void printScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (isCorrect(selections[i], questions[i])) {
                score++;
            }
        }
        System.out.println("Your score is: " + score + " out of " + questions.length);
    }

    private boolean isCorrect(String selection, Question question) {
        if (selection == null) {
            return false;
        }

        if (selection.equalsIgnoreCase("A")) {
            return question.answer().equalsIgnoreCase(question.getopt1());
        }
        if (selection.equalsIgnoreCase("B")) {
            return question.answer().equalsIgnoreCase(question.getopt2());
        }
        if (selection.equalsIgnoreCase("C")) {
            return question.answer().equalsIgnoreCase(question.getopt3());
        }
        if (selection.equalsIgnoreCase("D")) {
            return question.answer().equalsIgnoreCase(question.getopt4());
        }
        return selection.equalsIgnoreCase(question.answer());
    }
}

