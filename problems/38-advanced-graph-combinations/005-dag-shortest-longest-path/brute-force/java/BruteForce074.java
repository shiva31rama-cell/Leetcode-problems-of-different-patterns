import java.util.*;

class BruteForce074 {
    public long[] shortestPaths(int n, int[][] edges, int source) {
        long infinity = Long.MAX_VALUE / 4;
        long[] distance = new long[n];
        Arrays.fill(distance, infinity);
        distance[source] = 0;

        for (int round = 1; round < n; round++) {
            boolean changed = false;
            for (int[] edge : edges) {
                int from = edge[0], to = edge[1], weight = edge[2];
                if (distance[from] != infinity
                    && distance[from] + weight < distance[to]) {
                    distance[to] = distance[from] + weight;
                    changed = true;
                }
            }
            if (!changed) break;
        }
        return distance;
    }
}
