package OOPS;

import java.io.IOException;
import java.util.Scanner;


public class Id_name {
    public static class abc{
        String name;
        int id;
        String newname;

        public abc(String name, int id){
            this.name = name;
            this.id = id;
        }

        public void display(){
            System.out.println(name + " " + id);
        }

        public void setname(String name){
            this.name = name;
        }
    }
    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(System.in);
        abc a1 = new abc("nikunj", 1379);
        a1.display();
        a1.setname("kohli");
        a1.display();
    }


}
