package OOPS;

class Human{
    private int age = 25;
    public void getage(){
        System.out.println(age);
    }
}

class clas{
    public static void main(String[] args) {
        Human h1 = new Human();
        h1.getage();
    }
}
