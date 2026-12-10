import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Palindrome Number
        System.out.print("Enter a Number: ");
        int num = sc.nextInt();
        int temp = num, rev = 0;
        while (temp > 0) {
            int digit = temp % 10;
            rev = rev * 10 + digit;
            temp = temp / 10;
        }
        if (num == rev)
            System.out.println(num + " is Palindrome Number");
        else
            System.out.println(num + " is NOT Palindrome Number");

        // Palindrome String
        System.out.print("Enter a String: ");
        String str = sc.next();
        String revStr = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            revStr = revStr + str.charAt(i);
        }
        if (str.equals(revStr))
            System.out.println(str + " is Palindrome String");
        else
            System.out.println(str + " is NOT Palindrome String");

        sc.close();
    }
}

// Output:
// Enter a Number: 121
// 121 is Palindrome Number
// Enter a String: madam
// madam is Palindrome String
