class BruteForce021 {
    public boolean canJump(int[] nums) {
        return canReach(nums, 0);
    }

    private boolean canReach(int[] nums, int index) {
        if (index >= nums.length - 1) return true;

        int furthest = Math.min(index + nums[index], nums.length - 1);
        for (int next = index + 1; next <= furthest; next++) {
            if (canReach(nums, next)) {
                return true;
            }
        }
        return false;
    }
}
