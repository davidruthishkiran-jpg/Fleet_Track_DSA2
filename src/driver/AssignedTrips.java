package driver;

import java.util.List;
import java.util.Scanner;

import util.CSVUtil;
import util.DBUtil;

public class AssignedTrips {

    public void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("       ASSIGNED TRIPS        ");
            System.out.println("-----------------------------");
            System.out.println("  1. Add Trip");
            System.out.println("  2. View All Trips");
            System.out.println("  3. Back");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addTrip(sc);   break;
                case 2: showTrips();   break;
                case 3: return;
                default: System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }

    private void addTrip(Scanner sc) {

        System.out.print("Enter Trip ID          : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Source           : ");
        String src  = sc.nextLine().trim();

        System.out.print("Enter Destination      : ");
        String dest = sc.nextLine().trim();

        System.out.print("Enter Status (Pending/In Progress/Completed): ");
        String status = sc.nextLine().trim();

        // Save to CSV and PostgreSQL
        CSVUtil.appendRow(CSVUtil.TRIPS, id + "," + src + "," + dest + "," + status);
        DBUtil.saveTrip(id, src, dest, status);

        System.out.println("Trip saved: " + id + " | " + src + " -> " + dest
                + " | " + status);
        System.out.println("(Stored in data/trips.csv and PostgreSQL)");
    }

    private void showTrips() {

        List<String[]> rows = CSVUtil.readAll(CSVUtil.TRIPS);

        if (rows.isEmpty()) {
            System.out.println("No trips found. Add a trip first.");
            return;
        }

        System.out.println("\n--- All Trips (from data/trips.csv) ---");
        System.out.println("ID   | Source          | Destination     | Status");
        System.out.println("-----|-----------------|-----------------|----------");
        for (String[] r : rows) {
            System.out.printf("%-5s| %-16s| %-16s| %s%n",
                    r[0].trim(), r[1].trim(), r[2].trim(), r[3].trim());
        }
    }
}
