import java.util.Scanner;

public class QuizApplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "Which keyword is used to inherit a class in Java?",
            "Which method starts a thread?",
            "Which layout creates rows and columns?",
            "Which keyword is used to create a package?",
            "Which class is used to read user input?"
        };

        String[][] options = {
            {"implements", "extends", "this", "super"},
            {"run()", "stop()", "start()", "main()"},
            {"FlowLayout", "BorderLayout", "GridLayout", "CardLayout"},
            {"import", "class", "package", "static"},
            {"String", "Scanner", "Math", "System"}
        };

        int[] correctAnswers = {2, 3, 3, 3, 2};

        int score = 0;

        System.out.println("===== Java Quiz Application =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));
            System.out.println(questions[i]);

            for (int j = 0; j < options[i].length; j++) {
                System.out.println(
                    (j + 1) + ". " + options[i][j]
                );
            }

            int answer;

            while (true) {
                System.out.print("Enter your answer (1-4) ");
                if (sc.hasNextInt()) {
                    answer = sc.nextInt();
                    if (answer >= 1 && answer <= 4) {
                        break;
                    }
                } else {
                    sc.next();
                }
                System.out.println("Invalid choice. Try again.");
            }

            if (answer == correctAnswers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\n===== Quiz Result =====");
        System.out.println("Total Questions = " + questions.length);
        System.out.println("Correct Answers = " + score);
        System.out.println("Wrong Answers = "
                + (questions.length - score));

        double percentage = score * 100.0 / questions.length;

        System.out.println("Percentage = " + percentage + "%");

        sc.close();
    }
}
