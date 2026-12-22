import java.util.*;

class BruteForce057 {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        int bestKept = 0;
        long totalMasks = 1L << n;

        for (long mask = 0; mask < totalMasks; mask++) {
            List<int[]> chosen = new ArrayList<>();
            for (int index = 0; index < n; index++) {
                if ((mask & (1L << index)) != 0) {
                    chosen.add(intervals[index]);
                }
            }

            chosen.sort(Comparator.comparingInt(interval -> interval[0]));
            boolean valid = true;
            for (int index = 1; index < chosen.size(); index++) {
                if (chosen.get(index)[0] < chosen.get(index - 1)[1]) {
                    valid = false;
                    break;
                }
            }
            if (valid) bestKept = Math.max(bestKept, chosen.size());
        }
        return n - bestKept;
    }
}
