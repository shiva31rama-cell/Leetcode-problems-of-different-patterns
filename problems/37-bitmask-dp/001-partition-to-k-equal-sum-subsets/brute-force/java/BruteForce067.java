class BruteForce067 {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int total = 0;
        for (int value : nums) total += value;
        if (total % k != 0) return false;
        return place(nums, 0, new int[k], total / k);
    }

    private boolean place(int[] nums, int index, int[] bucketSums, int target) {
        if (index == nums.length) {
            for (int sum : bucketSums) {
                if (sum != target) return false;
            }
            return true;
        }

        for (int bucket = 0; bucket < bucketSums.length; bucket++) {
            if (bucketSums[bucket] + nums[index] > target) continue;
            bucketSums[bucket] += nums[index];
            if (place(nums, index + 1, bucketSums, target)) return true;
            bucketSums[bucket] -= nums[index];
        }
        return false;
    }
}
