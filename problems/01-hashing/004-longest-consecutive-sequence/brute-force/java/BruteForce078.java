class BruteForce078 {
    public int longestConsecutive(int[] nums) {
        int bestLength = 0;

        for (int value : nums) {
            // A value with a predecessor cannot begin a new sequence.
            if (contains(nums, value - 1)) {
                continue;
            }

            int currentLength = 1;
            int nextValue = value + 1;

            // Search the original array for every next consecutive value.
            while (contains(nums, nextValue)) {
                currentLength++;
                nextValue++;
            }

            bestLength = Math.max(bestLength, currentLength);
        }

        return bestLength;
    }

    private boolean contains(int[] nums, int target) {
        for (int value : nums) {
            if (value == target) {
                return true;
            }
        }

        return false;
    }
}
