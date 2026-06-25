package user;

import java.util.List;
import java.util.Scanner;

import dsa.Knapsack;
import util.CSVUtil;
import util.DBUtil;

public class CargoManager {

    public void optimizeCargo(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("     CARGO OPTIMIZATION      ");
            System.out.println("-----------------------------");
            System.out.println("  1. Run Optimization");
            System.out.println("  2. View Past Results");
            System.out.println("  3. Back");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: runOptimization(sc); break;
                case 2: viewResults();       break;
                case 3: return;
                default: System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }

    private void runOptimization(Scanner sc) {

        System.out.print("Enter number of cargo items: ");
        int n = sc.nextInt();

        int[] weights = new int[n];
        int[] values  = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("  Item " + (i + 1) + " weight: ");
            weights[i] = sc.nextInt();
            System.out.print("  Item " + (i + 1) + " value : ");
            values[i]  = sc.nextInt();
        }

        System.out.print("Enter max weight capacity: ");
        int W = sc.nextInt();

        Knapsack ks     = new Knapsack();
        int      result = ks.solve(W, weights, values, n);

        System.out.println("\nMax cargo value that fits: " + result);

        // Save each item + result to CSV and PostgreSQL
        for (int i = 0; i < n; i++) {
            CSVUtil.appendRow(CSVUtil.CARGO,
                    (i + 1) + "," + weights[i] + "," + values[i]
                    + "," + W + "," + result);
            DBUtil.saveCargo(i + 1, weights[i], values[i], W, result);
        }
        System.out.println("(Results saved in data/cargo.csv and PostgreSQL)");
    }

    private void viewResults() {

        List<String[]> rows = CSVUtil.readAll(CSVUtil.CARGO);

        if (rows.isEmpty()) {
            System.out.println("No cargo records found.");
            return;
        }

        System.out.println("\n--- Cargo Records (from data/cargo.csv) ---");
        System.out.println("Item | Weight | Value | Capacity | Max Value");
        System.out.println("-----|--------|-------|----------|----------");
        for (String[] r : rows) {
            System.out.printf("%-5s| %-7s| %-6s| %-9s| %s%n",
                    r[0].trim(), r[1].trim(), r[2].trim(),
                    r[3].trim(), r[4].trim());
        }
    }
}
