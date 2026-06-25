package dsa;

import java.util.Arrays;

public class Dijkstra {

    // ── Place names mapped to node indices ────────────────────────────────
    public static final String[] PLACES = {
        "Warehouse",      // 0
        "City Center",    // 1
        "Airport",        // 2
        "Industrial Zone",// 3
        "Port Terminal"   // 4
    };

    public static final int V = 5;

    // ── Adjacency matrix (distances in km, 0 = no direct road) ───────────
    //
    //                  Warehouse  CityCenter  Airport  Industrial  Port
    static int[][] graph = {
        /*Warehouse    */ { 0,        12,         0,       0,         0  },
        /*City Center  */ { 12,        0,        20,       0,         0  },
        /*Airport      */ { 0,        20,         0,      15,         8  },
        /*Industrial   */ { 0,         0,        15,       0,        25  },
        /*Port Terminal*/ { 0,         0,         8,      25,         0  }
    };

    /**
     * Finds the shortest route from src to dest.
     * Prints place names and the full path taken.
     *
     * @return distance in km, or -1 if no path exists
     */
    public int shortestRoute(int src, int dest) {

        int[]   dist   = new int[V];
        int[]   prev   = new int[V];        // to reconstruct the path
        boolean[] visited = new boolean[V];

        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            if (u == -1) break;
            visited[u] = true;

            for (int v = 0; v < V; v++) {
                if (!visited[v]
                        && graph[u][v] != 0
                        && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                    prev[v] = u;
                }
            }
        }

        System.out.println("\n--- Dijkstra Shortest Route ---");

        if (dist[dest] == Integer.MAX_VALUE) {
            System.out.println("No path found from "
                    + PLACES[src] + " to " + PLACES[dest] + ".");
            return -1;
        }

        // Reconstruct path
        String path = buildPath(prev, src, dest);

        System.out.println("From : " + PLACES[src]);
        System.out.println("To   : " + PLACES[dest]);
        System.out.println("Path : " + path);
        System.out.println("Total Distance : " + dist[dest] + " km");

        return dist[dest];
    }

    /** Builds a human-readable path string like A → B → C */
    private String buildPath(int[] prev, int src, int dest) {
        // Walk back from dest to src using prev[]
        int[]  temp  = new int[V];
        int    count = 0;
        int    cur   = dest;

        while (cur != -1) {
            temp[count++] = cur;
            cur = prev[cur];
        }

        // Reverse
        StringBuilder sb = new StringBuilder();
        for (int i = count - 1; i >= 0; i--) {
            sb.append(PLACES[temp[i]]);
            if (i > 0) sb.append(" → ");
        }
        return sb.toString();
    }

    private int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, minIdx = -1;
        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min    = dist[v];
                minIdx = v;
            }
        }
        return minIdx;
    }
}
