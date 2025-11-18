package OOPS;

public class StudentClass {



    public static void fun(Student x){
        System.out.print(x.name);
    }

    public static void main(String[] args) {
//        Student s1 = new Student();
//        s1.name="ayush";
//        s1.setRno(12);
//        s1.percent=12.3;
////        fun(s1);
//        System.out.println(s1.getRno());
        Student s1 = new Student("notnikunj", 122, 11.11);
        System.out.println(s1.getNoofstudents());
        Student s2 = new Student("anyone", 13, 12.22);
        System.out.println(s2.getNoofstudents());

    }
}