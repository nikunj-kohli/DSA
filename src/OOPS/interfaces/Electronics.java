package OOPS.interfaces;

import java.util.Scanner;

public class Electronics {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 2; i++) {
            int productId = Integer.parseInt(sc.nextLine());
            double basePrice = Double.parseDouble(sc.nextLine());
            int warranty = Integer.parseInt(sc.nextLine());
            int storage = Integer.parseInt(sc.nextLine());

            double priceWithTax = basePrice * 1.12;
            double storageCost = 0.0;
            if (storage > 64) {
                storageCost = (storage - 64) * 0.50;
            }
            double finalPrice = priceWithTax + storageCost;

            System.out.printf("Smartphone %d Details: Product ID: %d, Base Price: %.2f, Warranty (months): %d, Storage (GB): %d, Final Price: $%.2f%n",
                    i, productId, basePrice, warranty, storage, finalPrice);
        }

        sc.close();
    }
}