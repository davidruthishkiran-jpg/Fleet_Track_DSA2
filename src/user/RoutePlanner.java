package user;

import java.util.List;
import java.util.Scanner;

import dsa.Dijkstra;
import util.CSVUtil;
import util.DBUtil;

public class RoutePlanner {

    public void shortestRoute(Scanner sc) {

        // Show available locations
        System.out.println("\n--- Route Planner: Available Locations ---");
        for (int i = 0; i < Dijkstra.V; i++) {
            System.out.println("  " + i + ". " + Dijkstra.PLACES[i]);
        }

        System.out.print("\nEnter source location number      : ");
        int src = sc.nextInt();

        System.out.print("Enter destination location number : ");
        int dest = sc.nextInt();

        // Validate input
        if (src < 0 || src >= Dijkstra.V || dest < 0 || dest >= Dijkstra.V) {
            System.out.println("Invalid location number. Please enter 0 to "
                    + (Dijkstra.V - 1) + ".");
            return;
        }

        if (src == dest) {
            System.out.println("Source and destination are the same location.");
            return;
        }

        Dijkstra d        = new Dijkstra();
        int      distance = d.shortestRoute(src, dest);

        if (distance >= 0) {
            CSVUtil.appendRow(CSVUtil.ROUTES,
                    Dijkstra.PLACES[src] + "," + Dijkstra.PLACES[dest] + "," + distance);
            DBUtil.saveRoute(src, dest, distance);
            System.out.println("(Route saved in data/routes.csv and PostgreSQL)");
        }

        // Show all saved routes
        List<String[]> rows = CSVUtil.readAll(CSVUtil.ROUTES);
        if (!rows.isEmpty()) {
            System.out.println("\n--- Route History ---");
            System.out.printf("%-20s| %-20s| %s%n", "Source", "Destination", "Distance");
            System.out.println("---------------------|---------------------|----------");
            for (String[] r : rows) {
                System.out.printf("%-20s| %-20s| %s km%n",
                        r[0].trim(), r[1].trim(), r[2].trim());
            }
        }
    }
}
