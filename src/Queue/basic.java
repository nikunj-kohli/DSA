package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class basic {
    public static void main(String[] args) {
        Queue<Integer> qt = new LinkedList<>();
        qt.add(2);
        qt.add(1);
        qt.add(5);
        qt.add(3);
//        System.out.println(qt);
//        System.out.println(qt.element());
//        qt.remove();
//        qt.poll();
//        System.out.println(qt);
//        System.out.println(qt.isEmpty());




        //print all the elements in the queue
        while(qt.size()>0){
            System.out.print(qt.peek()+" ");
            qt.remove();
        }

        

    }
}
