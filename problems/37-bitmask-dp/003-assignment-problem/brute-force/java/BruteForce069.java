class BruteForce069 {
    public int minimumAssignmentCost(int[][] cost) {
        return assign(cost, 0, new boolean[cost.length]);
    }

    private int assign(int[][] cost, int worker, boolean[] usedJobs) {
        if (worker == cost.length) return 0;

        int best = Integer.MAX_VALUE;
        for (int job = 0; job < cost.length; job++) {
            if (!usedJobs[job]) {
                usedJobs[job] = true;
                best = Math.min(best,
                    cost[worker][job] + assign(cost, worker + 1, usedJobs));
                usedJobs[job] = false;
            }
        }
        return best;
    }
}
