import java.util.*;

class BruteForce056 {
    public int[] partitionAroundPivot(int[] nums, int pivot) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int less = 0, equal = 0, greater = 0;
        for (int value : sorted) {
            if (value < pivot) less++;
            else if (value == pivot) equal++;
            else greater++;
        }
        return new int[] { less, equal, greater };
    }
}
