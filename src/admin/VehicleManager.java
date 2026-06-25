package admin;

import java.util.List;
import java.util.Scanner;

import dsa.AVLTree;
import model.Vehicle;
import util.CSVUtil;
import util.DBUtil;

public class VehicleManager {

    private AVLTree tree = new AVLTree();

    // Load existing vehicles from CSV into AVL Tree when object is created
    public VehicleManager() {
        List<String[]> rows = CSVUtil.readAll(CSVUtil.VEHICLES);
        for (String[] row : rows) {
            try {
                int    id   = Integer.parseInt(row[0].trim());
                String name = row[1].trim();
                tree.root = tree.insert(tree.root, new Vehicle(id, name));
            } catch (Exception e) {
                // skip malformed rows
            }
        }
    }

    public void menu(Scanner sc) {

        int choice;

        while (true) {

            System.out.println("\n-----------------------------");
            System.out.println("     VEHICLE MANAGEMENT      ");
            System.out.println("-----------------------------");
            System.out.println("  1. Add Vehicle");
            System.out.println("  2. Display All Vehicles");
            System.out.println("  3. Back");
            System.out.println("-----------------------------");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1: addVehicle(sc);    break;
                case 2: displayVehicles(); break;
                case 3: return;
                default: System.out.println("Invalid choice. Please enter 1-3.");
            }
        }
    }

    private void addVehicle(Scanner sc) {

        System.out.print("Enter Vehicle ID   : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Vehicle Name : ");
        String name = sc.nextLine().trim();

        Vehicle v = new Vehicle(id, name);
        tree.root = tree.insert(tree.root, v);

        // Save to CSV and PostgreSQL
        CSVUtil.appendRow(CSVUtil.VEHICLES, id + "," + name);
        DBUtil.saveVehicle(id, name);

        System.out.println("Vehicle saved: " + v);
        System.out.println("(Stored in data/vehicles.csv and PostgreSQL)");
    }

    private void displayVehicles() {

        List<String[]> rows = CSVUtil.readAll(CSVUtil.VEHICLES);

        if (rows.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }

        System.out.println("\n--- All Vehicles (sorted by ID in AVL Tree) ---");
        tree.display(tree.root);
        System.out.println("Total: " + rows.size() + " vehicle(s) in data/vehicles.csv");
    }
}
