import java.util.Scanner;

class InvalidNameException extends Exception {
    InvalidNameException(String message) {
        super(message);
    }
}

public class NameValidation {

    static void validateName(String name)
            throws InvalidNameException {

        if (name.isEmpty()) {
            throw new InvalidNameException("Name cannot be empty.");
        }

        for (int i = 0; i < name.length(); i++) {
            if (Character.isDigit(name.charAt(i))) {
                throw new InvalidNameException(
                    "Name cannot contain numbers."
                );
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();

        try {
            validateName(name);
            System.out.println("Valid Name");
        } catch (InvalidNameException e) {
            System.out.println("Invalid Name");
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
