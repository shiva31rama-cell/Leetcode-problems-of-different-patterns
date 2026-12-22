import java.util.*;

class BruteForce072 {
    public int[] shortestPaths(int n, int[][] edges, int source) {
        List<List<int[]>> graph = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(new int[] { edge[1], edge[2] });
        }

        int[] distance = new int[n];
        Arrays.fill(distance, Integer.MAX_VALUE / 4);
        distance[source] = 0;

        PriorityQueue<int[]> queue = new PriorityQueue<>(
            Comparator.comparingInt(state -> state[1])
        );
        queue.offer(new int[] { source, 0 });

        while (!queue.isEmpty()) {
            int[] state = queue.poll();
            int vertex = state[0], currentDistance = state[1];
            if (currentDistance != distance[vertex]) continue;

            for (int[] edge : graph.get(vertex)) {
                int next = edge[0], weight = edge[1];
                if (currentDistance + weight < distance[next]) {
                    distance[next] = currentDistance + weight;
                    queue.offer(new int[] { next, distance[next] });
                }
            }
        }
        return distance;
    }
}
