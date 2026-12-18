import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileWriteDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter content to write: ");
        String content = sc.nextLine();

        try (FileWriter writer = new FileWriter("data.txt")) {
            writer.write(content);
            System.out.println("File created and data written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }

        sc.close();
    }
}
