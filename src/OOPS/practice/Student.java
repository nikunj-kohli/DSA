package OOPS;

public class Student {
    String name;
    int rno;
    double percent;
    int age;
    final String schoolName = "abc";
    private static int noofstudents;

    public int getNoofstudents(){
        return noofstudents;
    }

    public int getRno(){  //getter
        return rno;
    }

    public void setRno(int rno) {  //setter
        this.rno = rno;
    }

    public Student(String name, int rno, double percent){
        this.name=name;
        this.rno=rno;
        this.percent=percent;
        noofstudents++;
    }
}
