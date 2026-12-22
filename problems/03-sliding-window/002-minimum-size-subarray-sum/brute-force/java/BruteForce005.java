class BruteForce005 {
    public int minSubArrayLen(int target, int[] nums) {
        int bestLength = Integer.MAX_VALUE;

        for (int start = 0; start < nums.length; start++) {
            int sum = 0;
            for (int end = start; end < nums.length; end++) {
                sum += nums[end];
                if (sum >= target) {
                    bestLength = Math.min(bestLength, end - start + 1);
                    break;
                }
            }
        }
        return bestLength == Integer.MAX_VALUE ? 0 : bestLength;
    }
}
