package OOPS.practice;

import java.util.Scanner;

public class Smartphone {

    static class Phone{
        private int phoneID;
        private String brand;
        private double price;
        private double discount;

        Phone(int phoneID, String brand, double price){
            this.phoneID = phoneID;
            this.brand = brand;
            this.price = price;
            this.discount = 0.15 * price;
        }

        double getDiscountedPrice(){
            return price - discount;
        }

        void display(int index){
            System.out.printf("Smartphone %d: Phone ID: %d, Brand: %s, Original Price: %.2f, Discount: %.2f, Discounted Price: %.2f\n", index, phoneID, brand, price, discount, getDiscountedPrice());
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Phone [] arr = new Phone[3];

        for(int i = 0; i<arr.length; i++){
            int PhoneID = in.nextInt();
            in.nextLine();
            String brand = in.nextLine();
            double price = in.nextDouble();

            arr[i] = new Phone(PhoneID, brand, price);
        }

        for(int i = 0; i<arr.length; i++){
            arr[i].display(i+1);
        }
    }

}
