import java.util.*;

class BruteForce054 {
    private int bestStart;
    private int bestEnd;
    private int bestWidth;

    public int[] smallestRange(List<List<Integer>> lists) {
        bestWidth = Integer.MAX_VALUE;
        choose(lists, 0, new int[lists.size()]);
        return new int[] { bestStart, bestEnd };
    }

    private void choose(List<List<Integer>> lists, int listIndex, int[] values) {
        if (listIndex == lists.size()) {
            int minimum = Integer.MAX_VALUE;
            int maximum = Integer.MIN_VALUE;
            for (int value : values) {
                minimum = Math.min(minimum, value);
                maximum = Math.max(maximum, value);
            }
            if (maximum - minimum < bestWidth
                || (maximum - minimum == bestWidth && minimum < bestStart)) {
                bestWidth = maximum - minimum;
                bestStart = minimum;
                bestEnd = maximum;
            }
            return;
        }

        for (int value : lists.get(listIndex)) {
            values[listIndex] = value;
            choose(lists, listIndex + 1, values);
        }
    }
}
