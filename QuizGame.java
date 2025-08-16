package project;
import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] questions = {
            "What is the capital of France?",
            "Which planet is known as the Red Planet?",
            "Who wrote 'Romeo and Juliet'?",
            "What is 7 multiplied by 8?"
        };

        String[] options = {
            "a) Paris  b) London  c) Berlin  d) Madrid",
            "a) Earth  b) Mars  c) Jupiter  d) Saturn",
            "a) William Wordsworth  b) William Shakespeare  c) Charles Dickens  d) Mark Twain",
            "a) 54  b) 56  c) 58  d) 60"
        };

        char[] answers = {'a', 'b', 'b', 'b'};

        int score = 0;

        System.out.println("Welcome to the Quiz Game!");
        System.out.println("-------------------------");

        for (int i = 0; i < questions.length; i++) {
            System.out.println((i + 1) + ". " + questions[i]);
            System.out.println(options[i]);
            System.out.print("Your answer (a/b/c/d): ");
            char answer = scanner.next().toLowerCase().charAt(0);

            if (answer == answers[i]) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! The correct answer is " + answers[i] + ".\n");
            }
        }

        System.out.println("Quiz finished!");
        System.out.println("Your final score is: " + score + " out of " + questions.length);

        scanner.close();
    }
}
