package OOPS.practice;

import java.util.Scanner;

public class Distance {
    static class Pair {
        double double1;
        double double2;

        Pair(double double1, double double2) {
            this.double1 = double1;
            this.double2 = double2;
        }
    }

    static class D {
        int id;
        Pair point1;
        Pair point2;
        double distance;

        D(int id, double x1, double y1, double x2, double y2) {
            this.id = id;
            this.point1 = new Pair(x1, y1);
            this.point2 = new Pair(x2, y2);
            this.distance = 0; // will calculate later
        }

        void calculate() {
            distance = Math.sqrt(Math.pow((point2.double1 - point1.double1), 2)
                    + Math.pow((point2.double2 - point1.double2), 2));
        }

        void print() {
            System.out.printf("ID: %d, Point1: (%.2f, %.2f), Point2: (%.2f, %.2f), Distance: %.2f%n",
                    id, point1.double1, point1.double2, point2.double1, point2.double2, distance);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        D[] d1 = new D[5];

        for (int i = 0; i < 5; i++) {
            int id = in.nextInt();
            double x1 = in.nextDouble();
            double y1 = in.nextDouble();
            double x2 = in.nextDouble();
            double y2 = in.nextDouble();
            d1[i] = new D(id, x1, y1, x2, y2);
            d1[i].calculate();
        }

        for (D d : d1) {
            d.print();
        }
    }
}
