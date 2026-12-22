import java.util.*;

class BruteForce075 {
    private long best;
    private boolean[][] visited;

    public long shortestPathWithOneCoupon(int n, int[][] edges,
                                          int source, int target) {
        best = Long.MAX_VALUE;
        visited = new boolean[n][2];
        search(source, target, 0, 0, edges);
        return best == Long.MAX_VALUE ? -1 : best;
    }

    private void search(int vertex, int target, int couponUsed,
                        long cost, int[][] edges) {
        if (cost >= best) return;
        if (vertex == target) {
            best = Math.min(best, cost);
            return;
        }

        visited[vertex][couponUsed] = true;
        for (int[] edge : edges) {
            if (edge[0] != vertex) continue;
            int next = edge[1];
            int weight = edge[2];

            if (!visited[next][couponUsed]) {
                search(next, target, couponUsed, cost + weight, edges);
            }
            if (couponUsed == 0 && !visited[next][1]) {
                search(next, target, 1, cost, edges);
            }
        }
        visited[vertex][couponUsed] = false;
    }
}
