import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ReverseList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list1 = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            list1.add(sc.nextInt());
        }

        ArrayList<Integer> list2 = new ArrayList<>(list1);

        Collections.reverse(list2);

        System.out.println("Original List: " + list1);
        System.out.println("Reversed List: " + list2);

        sc.close();
    }
}
