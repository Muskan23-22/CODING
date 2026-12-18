import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.print("Enter word: ");
        String word = sc.nextLine().trim();

        if (word.isEmpty()) {
            System.out.println("Word cannot be empty.");
            sc.close();
            return;
        }

        Pattern pattern = Pattern.compile(
            "\\b" + Pattern.quote(word) + "\\b"
        );
        Matcher matcher = pattern.matcher(text);

        int count = 0;

        while (matcher.find()) {
            count++;
            System.out.println("Position = " + (matcher.start() + 1));
        }

        System.out.println("Total occurrences = " + count);

        sc.close();
    }
}
