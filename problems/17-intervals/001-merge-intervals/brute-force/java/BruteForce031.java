import java.util.*;

class BruteForce031 {
    public int[][] merge(int[][] intervals) {
        List<int[]> remaining = new ArrayList<>();
        for (int[] interval : intervals) {
            remaining.add(Arrays.copyOf(interval, 2));
        }

        boolean merged = true;
        while (merged) {
            merged = false;
            outer:
            for (int first = 0; first < remaining.size(); first++) {
                for (int second = first + 1; second < remaining.size(); second++) {
                    int[] a = remaining.get(first);
                    int[] b = remaining.get(second);

                    if (a[0] <= b[1] && b[0] <= a[1]) {
                        int[] union = {
                            Math.min(a[0], b[0]),
                            Math.max(a[1], b[1])
                        };
                        remaining.remove(second);
                        remaining.remove(first);
                        remaining.add(union);
                        merged = true;
                        break outer;
                    }
                }
            }
        }

        remaining.sort(Comparator.comparingInt(interval -> interval[0]));
        return remaining.toArray(new int[remaining.size()][]);
    }
}
