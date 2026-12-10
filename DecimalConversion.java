import java.util.Scanner;

public class DecimalConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Decimal Number: ");
        int num = sc.nextInt();

        System.out.println("Binary: " + Integer.toBinaryString(num));
        System.out.println("Octal: " + Integer.toOctalString(num));
        System.out.println("Hexadecimal: " + Integer.toHexString(num));
        sc.close();
    }
}

// Output:
// Enter Decimal Number: 25
// Binary: 11001
// Octal: 31
// Hexadecimal: 19
