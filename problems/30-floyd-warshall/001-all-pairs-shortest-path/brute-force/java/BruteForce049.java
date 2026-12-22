import java.util.*;

class BruteForce049 {
    public long[][] allPairsShortestPaths(int n, int[][] edges) {
        long infinity = Long.MAX_VALUE / 4;
        long[][] allDistances = new long[n][n];

        for (int source = 0; source < n; source++) {
            Arrays.fill(allDistances[source], infinity);
            allDistances[source][source] = 0;

            for (int round = 1; round < n; round++) {
                for (int[] edge : edges) {
                    int from = edge[0], to = edge[1], weight = edge[2];
                    if (allDistances[source][from] != infinity) {
                        allDistances[source][to] = Math.min(
                            allDistances[source][to],
                            allDistances[source][from] + weight
                        );
                    }
                }
            }
        }
        return allDistances;
    }
}
