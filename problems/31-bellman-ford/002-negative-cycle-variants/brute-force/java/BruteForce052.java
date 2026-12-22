import java.util.Arrays;

class BruteForce052 {
    public boolean hasNegativeCycle(int n, int[][] edges) {
        long[] distance = new long[n];
        Arrays.fill(distance, 0);

        for (int round = 0; round < n; round++) {
            boolean changed = false;
            for (int[] edge : edges) {
                int from = edge[0], to = edge[1], weight = edge[2];
                if (distance[from] + weight < distance[to]) {
                    distance[to] = distance[from] + weight;
                    changed = true;
                    if (round == n - 1) return true;
                }
            }
            if (!changed) return false;
        }
        return false;
    }
}
