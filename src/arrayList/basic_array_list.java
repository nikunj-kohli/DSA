package arrayList;
import java.util.ArrayList;
import java.util.Collections;

public class basic_array_list {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<Integer>();
        ArrayList<String> list2 = new ArrayList<String>();
        ArrayList<Boolean> list3 = new ArrayList<Boolean>();

        //add
        list.add(0);
        list.add(2);
        list.add(3);

        System.out.print(list);

        //get
        int element = list.get(0);
        System.out.print(element);

        //add element in-between
        list.add(1,1);
        System.out.print(list);

        //set
        list.set(0,5);
        System.out.print(list);

        //delete
        list.remove(3);
        System.out.print(list);

        //size
        int size = list.size();
        System.out.print(size);

        //loops
        for (int i = 0; i<list.size(); i++){
            System.out.print(list.get(i)+" ");
        }

        System.out.println();

        //sorting
        Collections.sort(list);
    }
}
