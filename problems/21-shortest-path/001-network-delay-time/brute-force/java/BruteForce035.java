import java.util.*;

class BruteForce035 {
    public int networkDelayTime(int[][] times, int n, int source) {
        int[] distance = new int[n + 1];
        Arrays.fill(distance, Integer.MAX_VALUE / 4);
        distance[source] = 0;

        for (int round = 1; round < n; round++) {
            boolean changed = false;
            for (int[] edge : times) {
                int from = edge[0];
                int to = edge[1];
                int weight = edge[2];

                if (distance[from] + weight < distance[to]) {
                    distance[to] = distance[from] + weight;
                    changed = true;
                }
            }
            if (!changed) break;
        }

        int maximum = 0;
        for (int vertex = 1; vertex <= n; vertex++) {
            if (distance[vertex] >= Integer.MAX_VALUE / 8) return -1;
            maximum = Math.max(maximum, distance[vertex]);
        }
        return maximum;
    }
}
