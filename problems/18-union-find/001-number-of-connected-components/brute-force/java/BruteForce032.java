import java.util.*;

class BruteForce032 {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int components = 0;

        for (int vertex = 0; vertex < n; vertex++) {
            if (!visited[vertex]) {
                components++;
                visit(vertex, graph, visited);
            }
        }
        return components;
    }

    private void visit(int vertex, List<List<Integer>> graph, boolean[] visited) {
        visited[vertex] = true;
        for (int neighbor : graph.get(vertex)) {
            if (!visited[neighbor]) {
                visit(neighbor, graph, visited);
            }
        }
    }
}
