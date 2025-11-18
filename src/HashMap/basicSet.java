package HashMap;

import java.util.HashSet;

public class basicSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(85);
        set.add(19);
        set.add(6);
        set.add(93);
        set.add(56);
        System.out.print(set);
        System.out.println();
//        System.out.print(set.contains(19));
        Object[] arr = set.toArray();
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }

    }
}
