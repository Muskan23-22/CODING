import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileAppendDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text to append: ");
        String text = sc.nextLine();

        try (FileWriter writer = new FileWriter("data.txt", true)) {
            writer.write(System.lineSeparator() + text);

            System.out.println("Data appended successfully.");

        } catch (IOException e) {
            System.out.println("Error appending data.");
        }

        sc.close();
    }
}
