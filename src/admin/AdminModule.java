package admin;

import java.util.Scanner;

public class AdminModule {

    public static void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("        ADMIN MODULE         ");
            System.out.println("-----------------------------");
            System.out.println("  1. Vehicle Management");
            System.out.println("  2. Fuel Analytics");
            System.out.println("  3. Driver Ranking");
            System.out.println("  4. Back to Main Menu");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: new VehicleManager().menu(sc); break;
                case 2: new FuelAnalytics().menu(sc);  break;
                case 3: DriverRanking.menu(sc);        break;
                case 4:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
    }
}
