package floydEnhanced;

import java.util.*;

public class floydEnhanced {
    static final int INF = 1000000000;

    public static void main(String[] args) {
        int n = 3;
        int[][] dist = {
                {0, 4, 5},
                {INF, 0, -2},
                {INF, INF, 0}
        };

        int[][] next = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (dist[i][j] != INF && i != j) {
                    next[i][j] = j;
                } else {
                    next[i][j] = -1;
                }
            }
        }

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] < INF && dist[k][j] < INF) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                            next[i][j] = next[i][k];
                        }
                    }
                }
            }
        }

        int u = 0, v = 2;
        System.out.println("Shortest Dist: " + dist[u][v]);
        System.out.print("Path: " + u);
        while (u != v && next[u][v] != -1) {
            u = next[u][v];
            System.out.print(" -> " + u);
        }
    }
}