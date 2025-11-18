package OOPS.practice;

import java.util.Scanner;

public class Employee {
    static class E {
        int id;
        String name;
        double basicsalary;
        double grossSalary;

        E(int id, String name, double basicsalary) {
            this.id = id;
            this.name = name;
            this.basicsalary = basicsalary;
            this.grossSalary = 0; // calculated later
        }

        void calculateGrossSalary() {
            double hra = 0.2 * basicsalary; // 20% HRA
            double da = 0.8 * basicsalary; // 80% DA
            grossSalary = basicsalary + hra + da;
        }

        void print() {
            System.out.printf("ID: %d, Name: %s, Basic Salary: %.2f, Gross Salary: %.2f%n",
                    id, name, basicsalary, grossSalary);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        E[] employees = new E[5];

        for (int i = 0; i < 5; i++) {
            int id = in.nextInt();
            String name = in.next();
            double salary = in.nextDouble();
            employees[i] = new E(id, name, salary);
            employees[i].calculateGrossSalary();
        }

        for (E emp : employees) {
            emp.print();
        }
    }
}
