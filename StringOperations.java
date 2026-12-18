import java.util.Scanner;
import java.util.Arrays;

class StringOperations
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String s1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String s2 = sc.nextLine();

        System.out.print("Enter third string: ");
        String s3 = sc.nextLine();

        // Sort strings in alphabetical order
        String arr[] = {s1, s2, s3};
        Arrays.sort(arr, String.CASE_INSENSITIVE_ORDER);

        System.out.println("\nStrings in alphabetical order:");

        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i]);
        }

        // Check whether one string is a substring of another
        System.out.print("\nEnter main string: ");
        String mainString = sc.nextLine();

        System.out.print("Enter substring to check: ");
        String subString = sc.nextLine();

        if (mainString.contains(subString))
        {
            System.out.println("Substring is present.");
        }
        else
        {
            System.out.println("Substring is not present.");
        }

        // Convert strings to uppercase
        System.out.println("\nStrings in uppercase:");
        System.out.println(s1.toUpperCase());
        System.out.println(s2.toUpperCase());
        System.out.println(s3.toUpperCase());

        sc.close();
    }
}