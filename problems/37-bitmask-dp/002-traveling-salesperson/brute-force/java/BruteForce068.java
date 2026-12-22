class BruteForce068 {
    public int shortestTour(int[][] distance) {
        boolean[] visited = new boolean[distance.length];
        visited[0] = true;
        return search(distance, 0, 1, 0, visited);
    }

    private int search(int[][] distance, int current, int visitedCount,
                       int cost, boolean[] visited) {
        if (visitedCount == distance.length) {
            return cost + distance[current][0];
        }

        int best = Integer.MAX_VALUE;
        for (int next = 0; next < distance.length; next++) {
            if (!visited[next]) {
                visited[next] = true;
                best = Math.min(best, search(
                    distance, next, visitedCount + 1,
                    cost + distance[current][next], visited
                ));
                visited[next] = false;
            }
        }
        return best;
    }
}
