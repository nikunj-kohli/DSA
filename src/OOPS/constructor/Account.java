package OOPS.constructor;

public class Account {
    int ac;
    String name;
    double balance;

    public Account(){
        System.out.println("Constructor called . . .");
    }
    public void show(){
        System.out.println(ac);
        System.out.println(name);
        System.out.println(balance);
    }
}
