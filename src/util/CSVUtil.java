package util;

import java.io.*;
import java.util.*;

public class CSVUtil {

    // ── folder where all CSV files are stored ──────────────────────────────
    private static final String DATA_DIR = "data/";

    public static final String VEHICLES  = DATA_DIR + "vehicles.csv";
    public static final String DRIVERS   = DATA_DIR + "drivers.csv";
    public static final String TRIPS     = DATA_DIR + "trips.csv";
    public static final String FUEL      = DATA_DIR + "fuel.csv";
    public static final String CARGO     = DATA_DIR + "cargo.csv";
    public static final String ROUTES    = DATA_DIR + "routes.csv";

    // ── make sure the data/ folder exists on first run ─────────────────────
    static {
        new File(DATA_DIR).mkdirs();
    }

    // ── append one row to a CSV file ───────────────────────────────────────
    public static void appendRow(String filePath, String row) {

        boolean isNew = !new File(filePath).exists();

        try (FileWriter fw = new FileWriter(filePath, true);
             PrintWriter pw = new PrintWriter(fw)) {

            // write header on first creation
            if (isNew) {
                pw.println(getHeader(filePath));
            }
            pw.println(row);

        } catch (IOException e) {
            System.out.println("ERROR writing to " + filePath + ": " + e.getMessage());
        }
    }

    // ── read all rows from a CSV file (skips header) ───────────────────────
    public static List<String[]> readAll(String filePath) {

        List<String[]> rows = new ArrayList<>();
        File f = new File(filePath);

        if (!f.exists()) return rows;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    rows.add(line.split(",", -1));
                }
            }
        } catch (IOException e) {
            System.out.println("ERROR reading " + filePath + ": " + e.getMessage());
        }
        return rows;
    }

    // ── headers for each CSV ───────────────────────────────────────────────
    private static String getHeader(String filePath) {
        if (filePath.equals(VEHICLES)) return "ID,Name";
        if (filePath.equals(DRIVERS))  return "ID,Name,Score";
        if (filePath.equals(TRIPS))    return "TripID,Source,Destination,Status";
        if (filePath.equals(FUEL))     return "Day,FuelLitres";
        if (filePath.equals(CARGO))    return "ItemNo,Weight,Value,Capacity,MaxValue";
        if (filePath.equals(ROUTES))   return "Source,Destination,ShortestDistance";
        return "Data";
    }
}
