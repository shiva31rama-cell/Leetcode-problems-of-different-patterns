class BruteForce047 {
    public int findMaximumXOR(int[] nums) {
        int best = 0;
        for (int left = 0; left < nums.length; left++) {
            for (int right = left + 1; right < nums.length; right++) {
                best = Math.max(best, nums[left] ^ nums[right]);
            }
        }
        return best;
    }
}
