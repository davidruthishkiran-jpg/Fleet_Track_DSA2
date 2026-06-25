package admin;

import java.util.List;
import java.util.Scanner;

import dsa.FenwickTree;
import util.CSVUtil;
import util.DBUtil;

public class FuelAnalytics {

    private FenwickTree fenwick = new FenwickTree();

    // Load saved fuel records into Fenwick Tree on start
    public FuelAnalytics() {
        List<String[]> rows = CSVUtil.readAll(CSVUtil.FUEL);
        for (String[] row : rows) {
            try {
                int day  = Integer.parseInt(row[0].trim());
                int fuel = Integer.parseInt(row[1].trim());
                fenwick.update(day, fuel);
            } catch (Exception e) {
                // skip malformed rows
            }
        }
    }

    public void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("       FUEL ANALYTICS        ");
            System.out.println("-----------------------------");
            System.out.println("  1. Add Fuel Record");
            System.out.println("  2. Query Total Fuel (Day 1 to N)");
            System.out.println("  3. Show All Records");
            System.out.println("  4. Back");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter day number (1-99): ");
                    int day  = sc.nextInt();
                    System.out.print("Enter fuel used (litres): ");
                    int fuel = sc.nextInt();

                    fenwick.update(day, fuel);
                    CSVUtil.appendRow(CSVUtil.FUEL, day + "," + fuel);
                    DBUtil.saveFuel(day, fuel);

                    System.out.println("Fuel record saved for Day " + day
                            + ": " + fuel + " litres.");
                    System.out.println("(Stored in data/fuel.csv and PostgreSQL)");
                    break;

                case 2:
                    System.out.print("Enter day number to query total up to: ");
                    int qDay  = sc.nextInt();
                    int total = fenwick.query(qDay);
                    System.out.println("Total fuel used from Day 1 to Day "
                            + qDay + ": " + total + " litres.");
                    break;

                case 3:
                    List<String[]> rows = CSVUtil.readAll(CSVUtil.FUEL);
                    if (rows.isEmpty()) {
                        System.out.println("No fuel records found.");
                    } else {
                        System.out.println("\n--- Fuel Records (from data/fuel.csv) ---");
                        System.out.println("Day  | Fuel (L)");
                        System.out.println("-----|----------");
                        for (String[] r : rows) {
                            System.out.printf("%-5s| %s%n", r[0].trim(), r[1].trim());
                        }
                    }
                    break;

                case 4:
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 1-4.");
            }
        }
    }
}
