class BruteForce051 {
    private int best;

    public int findCheapestPrice(int n, int[][] flights,
                                 int source, int destination, int k) {
        best = Integer.MAX_VALUE;
        search(source, destination, k + 1, 0, flights);
        return best == Integer.MAX_VALUE ? -1 : best;
    }

    private void search(int city, int destination, int edgesLeft,
                        int cost, int[][] flights) {
        if (cost >= best) return;
        if (city == destination) {
            best = Math.min(best, cost);
            return;
        }
        if (edgesLeft == 0) return;

        for (int[] flight : flights) {
            if (flight[0] == city) {
                search(flight[1], destination, edgesLeft - 1,
                    cost + flight[2], flights);
            }
        }
    }
}
