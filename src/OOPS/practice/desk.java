package OOPS;

import java.util.Scanner;

public class desk {
    static class card {
        String name;
        int id;

        public card(String name, int id) {
            this.name = name;
            this.id = id;
        }

        public void display() {
                System.out.println(name + " " + id);
        }
    }

    public static void main(String[] args) {
//        card c1 = new card("nikunj", 1379);
//        card c2 = new card("tanmay", 1380);
//        card c3 = new card("madhav", 1381);
//        card c4 = new card("nishant", 1381);

        card[] arr = new card[4];
        arr[0] = new card("nikunj", 1379);
        arr[1] = new card("nishant", 1380);
        arr[2] = new card("tanmay", 1381);
        arr[3] = new card("madhav", 1382);

        for (card c : arr) {
            c.display();
        }
    }
}
