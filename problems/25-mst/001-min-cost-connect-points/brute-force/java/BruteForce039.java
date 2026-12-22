import java.util.*;

class BruteForce039 {
    public int minCostConnectPoints(int[][] points) {
        int count = points.length;
        if (count <= 1) return 0;

        boolean[] connected = new boolean[count];
        int[] bestEdge = new int[count];
        Arrays.fill(bestEdge, Integer.MAX_VALUE);
        bestEdge[0] = 0;

        int totalCost = 0;
        for (int step = 0; step < count; step++) {
            int next = -1;
            for (int vertex = 0; vertex < count; vertex++) {
                if (!connected[vertex]
                    && (next == -1 || bestEdge[vertex] < bestEdge[next])) {
                    next = vertex;
                }
            }

            connected[next] = true;
            totalCost += bestEdge[next];

            for (int vertex = 0; vertex < count; vertex++) {
                if (!connected[vertex]) {
                    int cost = Math.abs(points[next][0] - points[vertex][0])
                        + Math.abs(points[next][1] - points[vertex][1]);
                    bestEdge[vertex] = Math.min(bestEdge[vertex], cost);
                }
            }
        }
        return totalCost;
    }
}
