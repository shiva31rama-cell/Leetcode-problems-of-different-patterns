import java.util.*;

class BruteForce019 {
    public int findKthLargest(int[] nums, int k) {
        int[] copy = Arrays.copyOf(nums, nums.length);
        Arrays.sort(copy);
        return copy[copy.length - k];
    }
}
