class BruteForce018 {
    public int findCircleNum(int[][] isConnected) {
        int cities = isConnected.length;
        boolean[] visited = new boolean[cities];
        int provinces = 0;

        for (int city = 0; city < cities; city++) {
            if (!visited[city]) {
                provinces++;
                visit(city, isConnected, visited);
            }
        }
        return provinces;
    }

    private void visit(int city, int[][] graph, boolean[] visited) {
        visited[city] = true;
        for (int next = 0; next < graph.length; next++) {
            if (graph[city][next] == 1 && !visited[next]) {
                visit(next, graph, visited);
            }
        }
    }
}
