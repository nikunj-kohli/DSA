package OOPS.practice;

import java.util.Scanner;

public class Parallelogram {
    static class Para{
        private double base;
        private double height;
        static int totalPara;

        public Para(){
            totalPara++;
        }

        public void setDimension(double base, double height){
            this.base = base;
            this.height = height;
        }

        public void deletePara(){
            totalPara--;
        }

        public static int getTotal(){
            return totalPara;
        }

        public double getarea(){
            return base * height;
        }

        public void display(int index){
            System.out.printf("Parallelogram %d: Base: %.2f, Height: %.2f, Area: %.2f\n", index, base, height, getarea());
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Para [] arr = new Para[3];

        for(int i = 0; i<arr.length; i++){
            double base = in.nextDouble();
            double height = in.nextDouble();

            arr[i] = new Para();
            arr[i].setDimension(base, height);
        }

        for (int i = 0; i < arr.length; i++) {
            arr[i].display(i + 1);
        }

        System.out.println("Total Parallelograms: " + Para.getTotal());
    }
}
