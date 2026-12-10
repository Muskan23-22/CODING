import java.util.Scanner;

public class PowerSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of x: ");
        double x = sc.nextDouble();
        System.out.print("Enter number of terms n: ");
        int n = sc.nextInt();

        double sum = 1.0;
        double term = 1.0;

        for (int i = 1; i <= n; i++) {
            term = term * x / i;
            sum = sum + term;
        }

        System.out.println("Sum of Power Series is: " + sum);
        sc.close();
    }
}

// Output:
// Enter value of x: 2
// Enter number of terms n: 5
// Sum of Power Series is: 7.266666666666667
