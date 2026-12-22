class BruteForce038 {
    public boolean canPartition(int[] nums) {
        int total = 0;
        for (int value : nums) total += value;
        if (total % 2 != 0) return false;
        return choose(nums, 0, total / 2);
    }

    private boolean choose(int[] nums, int index, int remaining) {
        if (remaining == 0) return true;
        if (index == nums.length || remaining < 0) return false;

        return choose(nums, index + 1, remaining - nums[index])
            || choose(nums, index + 1, remaining);
    }
}
