import java.util.Scanner;

public class CountString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();

        int vowels = 0, consonants = 0, words = 0, characters = 0;

        str = str.toLowerCase();
        characters = str.length();

        String[] wordArray = str.trim().split("\\s+");
        words = wordArray.length;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                    vowels++;
                else
                    consonants++;
            }
        }

        System.out.println("Characters: " + characters);
        System.out.println("Words: " + words);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        sc.close();
    }
}

// Output:
// Enter a String: Hello World
// Characters: 11
// Words: 2
// Vowels: 3
// Consonants: 7
