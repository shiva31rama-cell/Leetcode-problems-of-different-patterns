import java.util.*;

class BruteForce058 {
    public int maxWeight(int[][] jobs) {
        int n = jobs.length;
        int bestWeight = 0;
        long totalMasks = 1L << n;

        for (long mask = 0; mask < totalMasks; mask++) {
            List<int[]> chosen = new ArrayList<>();
            int weight = 0;

            for (int index = 0; index < n; index++) {
                if ((mask & (1L << index)) != 0) {
                    chosen.add(jobs[index]);
                    weight += jobs[index][2];
                }
            }

            chosen.sort(Comparator.comparingInt(job -> job[0]));
            boolean valid = true;
            for (int index = 1; index < chosen.size(); index++) {
                if (chosen.get(index)[0] < chosen.get(index - 1)[1]) {
                    valid = false;
                    break;
                }
            }
            if (valid) bestWeight = Math.max(bestWeight, weight);
        }
        return bestWeight;
    }
}
