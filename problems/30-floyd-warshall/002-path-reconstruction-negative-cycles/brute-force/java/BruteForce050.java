import java.util.*;

class BruteForce050 {
    static class Result {
        long[][] distance;
        int[][] parent;
        boolean[][] affectedByNegativeCycle;
    }

    public Result solve(int n, int[][] edges) {
        long infinity = Long.MAX_VALUE / 4;
        Result result = new Result();
        result.distance = new long[n][n];
        result.parent = new int[n][n];
        result.affectedByNegativeCycle = new boolean[n][n];

        for (int source = 0; source < n; source++) {
            Arrays.fill(result.distance[source], infinity);
            Arrays.fill(result.parent[source], -1);
            result.distance[source][source] = 0;

            for (int round = 1; round < n; round++) {
                for (int[] edge : edges) {
                    int from = edge[0], to = edge[1], weight = edge[2];
                    if (result.distance[source][from] != infinity
                        && result.distance[source][from] + weight
                            < result.distance[source][to]) {
                        result.distance[source][to] =
                            result.distance[source][from] + weight;
                        result.parent[source][to] = from;
                    }
                }
            }

            for (int[] edge : edges) {
                int from = edge[0], to = edge[1], weight = edge[2];
                if (result.distance[source][from] != infinity
                    && result.distance[source][from] + weight
                        < result.distance[source][to]) {
                    result.affectedByNegativeCycle[source][to] = true;
                }
            }
        }
        return result;
    }
}
