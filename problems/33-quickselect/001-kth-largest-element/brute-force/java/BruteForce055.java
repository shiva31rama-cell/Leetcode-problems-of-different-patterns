import java.util.*;

class BruteForce055 {
    public int findKthLargest(int[] nums, int k) {
        int[] copy = nums.clone();
        Arrays.sort(copy);
        return copy[copy.length - k];
    }
}
