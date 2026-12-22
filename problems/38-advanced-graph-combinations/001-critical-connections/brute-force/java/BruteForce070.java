import java.util.*;

class BruteForce070 {
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> bridges = new ArrayList<>();

        for (int skipped = 0; skipped < connections.size(); skipped++) {
            List<List<Integer>> graph = buildGraph(n, connections, skipped);
            boolean[] visited = new boolean[n];
            visit(0, graph, visited);

            List<Integer> edge = connections.get(skipped);
            if (!visited[edge.get(0)] || !visited[edge.get(1)]) {
                bridges.add(edge);
            }
        }
        return bridges;
    }

    private List<List<Integer>> buildGraph(
        int n, List<List<Integer>> edges, int skipped
    ) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) graph.add(new ArrayList<>());

        for (int index = 0; index < edges.size(); index++) {
            if (index == skipped) continue;
            int first = edges.get(index).get(0);
            int second = edges.get(index).get(1);
            graph.get(first).add(second);
            graph.get(second).add(first);
        }
        return graph;
    }

    private void visit(int vertex, List<List<Integer>> graph, boolean[] visited) {
        visited[vertex] = true;
        for (int next : graph.get(vertex)) {
            if (!visited[next]) visit(next, graph, visited);
        }
    }
}
