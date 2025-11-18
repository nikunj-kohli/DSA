package belt_practice.Brown;

import java.util.ArrayList;
import java.util.*;

public class PermutationSequence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int k = in.nextInt();


        int fact = 1;
        k -= 1;
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            fact *= i;
            list.add(i);
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            fact /= n - i;
            int index = k / fact;
            sb.append(list.get(index));
            list.remove(index);
            k = k % fact;
        }

        System.out.print(sb.toString());
    }
}
