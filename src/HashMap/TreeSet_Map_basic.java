package HashMap;

import java.util.TreeSet;

public class TreeSet_Map_basic {
    public static void main(String[] args) {
        TreeSet<Integer> map = new TreeSet<>();
        map.add(23);
        map.add(2646);
        map.add(77);
        map.add(412);
        map.add(53);
        for (int ele : map){
            System.out.print(ele+" ");
        }
        System.out.println();


    }
}
