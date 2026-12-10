import java.util.Scanner;

public class HarmonicSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        double sum = 0.0;

        for (int i = 1; i <= n; i++) {
            sum = sum + (1.0 / i);
        }

        System.out.println("Sum of Harmonic Series upto " + n + " terms is: " + sum);
        sc.close();
    }
}

// Output:
// Enter value of n: 5
// Sum of Harmonic Series upto 5 terms is: 2.283333333333333

