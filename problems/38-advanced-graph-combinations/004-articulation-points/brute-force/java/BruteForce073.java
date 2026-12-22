import java.util.*;

class BruteForce073 {
    public List<Integer> articulationPoints(int n, int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int vertex = 0; vertex < n; vertex++) graph.add(new ArrayList<>());
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
            graph.get(edge[1]).add(edge[0]);
        }

        int originalComponents = countComponents(graph, -1);
        List<Integer> answer = new ArrayList<>();

        for (int removed = 0; removed < n; removed++) {
            int afterRemoval = countComponents(graph, removed);
            if (afterRemoval > originalComponents) answer.add(removed);
        }
        return answer;
    }

    private int countComponents(List<List<Integer>> graph, int removed) {
        boolean[] visited = new boolean[graph.size()];
        int count = 0;

        for (int vertex = 0; vertex < graph.size(); vertex++) {
            if (vertex == removed || visited[vertex]) continue;
            count++;
            visit(vertex, removed, graph, visited);
        }
        return count;
    }

    private void visit(int vertex, int removed,
                       List<List<Integer>> graph, boolean[] visited) {
        visited[vertex] = true;
        for (int neighbor : graph.get(vertex)) {
            if (neighbor != removed && !visited[neighbor]) {
                visit(neighbor, removed, graph, visited);
            }
        }
    }
}
