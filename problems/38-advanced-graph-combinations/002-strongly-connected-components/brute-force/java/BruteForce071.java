import java.util.*;

class BruteForce071 {
    public List<List<Integer>> stronglyConnectedComponents(
        int n, int[][] edges
    ) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) graph.add(new ArrayList<>());
        for (int[] edge : edges) graph.get(edge[0]).add(edge[1]);

        boolean[][] reach = new boolean[n][n];
        for (int source = 0; source < n; source++) {
            dfs(source, source, graph, reach[source]);
        }

        boolean[] assigned = new boolean[n];
        List<List<Integer>> components = new ArrayList<>();

        for (int vertex = 0; vertex < n; vertex++) {
            if (assigned[vertex]) continue;
            List<Integer> component = new ArrayList<>();
            for (int other = vertex; other < n; other++) {
                if (!assigned[other] && reach[vertex][other]
                    && reach[other][vertex]) {
                    component.add(other);
                    assigned[other] = true;
                }
            }
            components.add(component);
        }
        return components;
    }

    private void dfs(int source, int vertex, List<List<Integer>> graph,
                     boolean[] reachable) {
        if (reachable[vertex]) return;
        reachable[vertex] = true;
        for (int next : graph.get(vertex)) {
            dfs(source, next, graph, reachable);
        }
    }
}
