package main;

import java.util.Scanner;
import admin.AdminModule;
import driver.DriverModule;
import user.UserModule;
import util.DBConnection;
import util.DBUtil;

public class FleetTrackMain {

    public static void main(String[] args) {

        // Initialize database schema
        DBUtil.initSchema();

        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {

            System.out.println("\n=============================");
            System.out.println("       FLEETTRACK SYSTEM     ");
            System.out.println("=============================");
            System.out.println("  1. Admin");
            System.out.println("  2. User");
            System.out.println("  3. Driver");
            System.out.println("  4. Exit");
            System.out.println("=============================");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: AdminModule.menu(sc);  break;
                case 2: UserModule.menu(sc);   break;
                case 3: DriverModule.menu(sc); break;
                case 4:
                    System.out.println("\nExiting FleetTrack. Goodbye!");
                    DBConnection.close();
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
    }
}
