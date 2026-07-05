import java.util.Scanner;

public class QuizApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "1. What is the capital of India?",
                "2. Which language is used for Java programming?",
                "3. How many days are there in a week?"
        };

        String[][] options = {
                {"A. Mumbai", "B. Delhi", "C. Kolkata", "D. Chennai"},
                {"A. Python", "B. Java", "C. C++", "D. HTML"},
                {"A. 5", "B. 6", "C. 7", "D. 8"}
        };

        char[] answers = {'B', 'B', 'C'};

        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct Answer: " + answers[i]);
            }
        }

        System.out.println("\n===== Quiz Result =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        sc.close();
    }
}
