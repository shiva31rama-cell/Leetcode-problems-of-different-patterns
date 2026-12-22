class BruteForce036 {
    public int lengthOfLIS(int[] nums) {
        return longest(nums, 0, -1);
    }

    private int longest(int[] nums, int index, int previousIndex) {
        if (index == nums.length) return 0;

        int skip = longest(nums, index + 1, previousIndex);
        int take = 0;
        if (previousIndex == -1 || nums[index] > nums[previousIndex]) {
            take = 1 + longest(nums, index + 1, index);
        }
        return Math.max(skip, take);
    }
}
