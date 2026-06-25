package user;

import java.util.Scanner;

public class UserModule {

    public static void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("         USER MODULE         ");
            System.out.println("-----------------------------");
            System.out.println("  1. Shortest Route");
            System.out.println("  2. Cargo Optimization");
            System.out.println("  3. Back to Main Menu");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: new RoutePlanner().shortestRoute(sc);  break;
                case 2: new CargoManager().optimizeCargo(sc);  break;
                case 3:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }
}
