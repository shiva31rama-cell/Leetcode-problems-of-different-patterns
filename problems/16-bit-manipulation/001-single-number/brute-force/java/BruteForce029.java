class BruteForce029 {
    public int singleNumber(int[] nums) {
        for (int candidate : nums) {
            int occurrences = 0;
            for (int value : nums) {
                if (value == candidate) {
                    occurrences++;
                }
            }
            if (occurrences == 1) {
                return candidate;
            }
        }
        return -1;
    }
}
