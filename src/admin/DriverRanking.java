package admin;

import java.util.List;
import java.util.Scanner;

import util.CSVUtil;
import util.DBUtil;

public class DriverRanking {

    public static void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("       DRIVER RANKING        ");
            System.out.println("-----------------------------");
            System.out.println("  1. Add Driver Score");
            System.out.println("  2. Show Rankings");
            System.out.println("  3. Back");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addDriver(sc);   break;
                case 2: showRankings();  break;
                case 3: return;
                default: System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }

    private static void addDriver(Scanner sc) {

        System.out.print("Enter Driver ID   : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Driver Name : ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Score       : ");
        int score = sc.nextInt();
        sc.nextLine();

        // Save to CSV and PostgreSQL
        CSVUtil.appendRow(CSVUtil.DRIVERS, id + "," + name + "," + score);
        DBUtil.saveDriver(id, name, score);

        System.out.println("Driver saved: ID=" + id + "  Name=" + name
                + "  Score=" + score);
        System.out.println("(Stored in data/drivers.csv and PostgreSQL)");
    }

    private static void showRankings() {

        List<String[]> rows = CSVUtil.readAll(CSVUtil.DRIVERS);

        if (rows.isEmpty()) {
            System.out.println("No drivers found. Add drivers first.");
            return;
        }

        // Bubble sort descending by score (index 2)
        for (int i = 0; i < rows.size() - 1; i++) {
            for (int j = 0; j < rows.size() - 1 - i; j++) {
                int s1 = Integer.parseInt(rows.get(j)[2].trim());
                int s2 = Integer.parseInt(rows.get(j + 1)[2].trim());
                if (s1 < s2) {
                    String[] tmp = rows.get(j);
                    rows.set(j, rows.get(j + 1));
                    rows.set(j + 1, tmp);
                }
            }
        }

        System.out.println("\n--- Driver Rankings (from data/drivers.csv) ---");
        System.out.println("Rank | ID  | Name             | Score");
        System.out.println("-----|-----|------------------|------");
        for (int i = 0; i < rows.size(); i++) {
            String[] r = rows.get(i);
            System.out.printf("%-5d| %-4s| %-17s| %s%n",
                    (i + 1), r[0].trim(), r[1].trim(), r[2].trim());
        }
    }
}
