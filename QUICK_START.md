# Quick Start - Run FleetTrack with PostgreSQL

## ⚠️ BEFORE RUNNING - Required Setup

### Download PostgreSQL JDBC Driver

1. **Download the driver** (choose one method):
   
   **Option A - Direct Download:**
   - Visit: https://jdbc.postgresql.org/download/
   - Download: `postgresql-42.7.4.jar` (or latest version)
   
   **Option B - Maven Central:**
   - Visit: https://repo1.maven.org/maven2/org/postgresql/postgresql/
   - Download the latest `.jar` file

2. **Save the jar file** to a known location (e.g., `E:\drivers\postgresql-42.7.4.jar`)

### Add to Eclipse Build Path

1. In Eclipse, **right-click** your project (`Fleet_Track_DSA2`)
2. Select **Build Path** → **Configure Build Path**
3. Click the **Libraries** tab
4. Click **Add External JARs...**
5. Navigate to where you saved `postgresql-42.7.4.jar`
6. Select it and click **Open**
7. Click **Apply and Close**

Your `.classpath` file should now include:
```xml
<classpathentry kind="lib" path="E:/path/to/postgresql-42.7.4.jar"/>
```

## Running the Application

### Step 1: Ensure PostgreSQL is Running

Make sure PostgreSQL service is running and your `fleettrack` database exists.

### Step 2: Run FleetTrackMain

**In Eclipse:**
1. Open `src/main/FleetTrackMain.java`
2. Right-click in the editor → **Run As** → **Java Application**

**Expected Console Output:**
```
[DB] Connected to PostgreSQL – fleettrack
[DB] Schema ready.

=============================
       FLEETTRACK SYSTEM     
=============================
  1. Admin
  2. User
  3. Driver
  4. Exit
=============================
Enter choice: 
```

## What Happens When You Run

1. ✅ Connects to PostgreSQL (`localhost:5432/fleettrack`)
2. ✅ Creates all required tables automatically (if they don't exist)
3. ✅ Displays the main menu
4. ✅ All data entered will be saved to **both** CSV files and PostgreSQL

## Test the Database Connection

1. Run the application
2. Choose **Admin** (1) → **Vehicle Management** (1) → **Add Vehicle** (1)
3. Enter:
   ```
   Vehicle ID   : 101
   Vehicle Name : Tesla Model S
   ```
4. Open pgAdmin or your PostgreSQL client
5. Run:
   ```sql
   SELECT * FROM vehicles;
   ```
   You should see your vehicle!

## Common Issues

### ❌ "ClassNotFoundException: org.postgresql.Driver"
**Fix:** You haven't added the JDBC driver to build path. Follow "Add to Eclipse Build Path" above.

### ❌ "Could not connect to fleettrack database"
**Fix:** 
- Check if PostgreSQL is running
- Verify database name: `fleettrack` exists
- Check credentials in `src/util/DBConnection.java`:
  ```java
  private static final String USER     = "postgres";
  private static final String PASSWORD = "root";
  ```

### ❌ "Connection refused"
**Fix:** PostgreSQL is not running. Start the PostgreSQL service.

## Success Indicators

✅ You see: `[DB] Connected to PostgreSQL – fleettrack`
✅ You see: `[DB] Schema ready.`
✅ Main menu appears
✅ When you add data, you see: `(Stored in data/....csv and PostgreSQL)`
✅ Data appears in PostgreSQL when queried

## Alternative: Run Without PostgreSQL

If you want to run the app **without** database (CSV only):

1. Comment out in `FleetTrackMain.java`:
   ```java
   // DBUtil.initSchema();  // Comment this
   ```
2. Comment out in `FleetTrackMain.java`:
   ```java
   // DBConnection.close();  // Comment this
   ```
3. Comment out all `DBUtil.save...()` calls in all modules

But with the JDBC driver added, everything should work seamlessly!
