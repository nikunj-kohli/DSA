package OOPS.interfaces;

import java.util.Scanner;

public class SalesManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 2; i++) {
            String name = sc.nextLine();
            int age = Integer.parseInt(sc.nextLine());
            int employeeID = Integer.parseInt(sc.nextLine());
            double basicSalary = Double.parseDouble(sc.nextLine());
            double sales = Double.parseDouble(sc.nextLine());
            double commissionRate = Double.parseDouble(sc.nextLine());

            double totalSalary = basicSalary + (sales * commissionRate);

            System.out.printf("Sales Manager %d: Name: %s, Age: %d, Employee ID: %d, Basic Salary: %.2f, Sales: %.2f, Commission Rate: %.2f, Total Salary: %.2f%n",
                    i, name, age, employeeID, basicSalary, sales, commissionRate, totalSalary);
        }

        sc.close();
    }
}