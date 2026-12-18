import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PermutationDemo {

    static void permute(List<Integer> list, int index) {
        if (index == list.size()) {
            System.out.println(list);
            return;
        }

        for (int i = index; i < list.size(); i++) {
            Collections.swap(list, index, i);

            permute(list, index + 1);

            Collections.swap(list, index, i);
        }
    }

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();

        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println("All possible permutations");

        permute(list, 0);
    }
}
