package javalnventory;

import java.util.Scanner;

public class ProductTesterPart5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numProducts = 0;

        while (true) {
            System.out.print("Enter number of DVD products to add: ");
            if (scanner.hasNextInt()) {
                numProducts = scanner.nextInt();
                if (numProducts >= 0) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("Please enter a non-negative integer.");
        }

        if (numProducts == 0) {
            System.out.println("No products entered.");
            scanner.close();
            return;
        }

        DVD[] dvds = new DVD[numProducts];

        for (int i = 0; i < numProducts; i++) {
            System.out.println("\nEntering details for DVD Product " + (i + 1) + ":");
            System.out.print("Item Number: ");
            int itemNum = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Product Name: ");
            String name = scanner.nextLine();

            System.out.print("Units in Stock: ");
            int units = scanner.nextInt();

            System.out.print("Price per unit: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Movie Title: ");
            String movieTitle = scanner.nextLine();

            System.out.print("Length in minutes: ");
            int length = scanner.nextInt();
            scanner.nextLine();

            dvds[i] = new DVD(itemNum, name, units, price, movieTitle, length);

            System.out.print("Do you want to add or deduct units from inventory? (add/deduct/none): ");
            String action = scanner.nextLine().trim().toLowerCase();

            if (action.equals("add")) {
                System.out.print("Enter units to add: ");
                int count = scanner.nextInt();
                scanner.nextLine();
                dvds[i].addUnits(count);
            } else if (action.equals("deduct")) {
                System.out.print("Enter units to deduct: ");
                int count = scanner.nextInt();
                scanner.nextLine();
                dvds[i].deductUnits(count);
            }
        }

        System.out.println("\n=== INVENTORY DISPLAY ===");
        for (int i = 0; i < dvds.length; i++) {
            System.out.println("\n--- Product " + (i + 1) + " ---");
            System.out.println(dvds[i].toString());
        }

        scanner.close();
    }
}
