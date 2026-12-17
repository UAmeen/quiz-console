public class QuizConsole {
    public static void main(String[] args) {
        QuestionService qs = new QuestionService();
        System.out.println("=== Quiz Console ===");
        qs.displayQuestions();
        qs.printScore();
    }
}
