package driver;

import java.util.Scanner;

public class DriverModule {

    public static void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("       DRIVER MODULE         ");
            System.out.println("-----------------------------");
            System.out.println("  1. Assigned Trips");
            System.out.println("  2. Navigation (Shortest Route)");
            System.out.println("  3. Back to Main Menu");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: new AssignedTrips().menu(sc); break;
                case 2: new Navigation().navigate(sc); break;
                case 3:
                    System.out.println("Returning to Main Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }
}
