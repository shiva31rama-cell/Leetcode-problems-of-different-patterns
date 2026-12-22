class BruteForce040 {
    private final int[] values;

    BruteForce040(int[] nums) {
        values = nums.clone();
    }

    public void update(int index, int value) {
        values[index] = value;
    }

    public int sumRange(int left, int right) {
        int sum = 0;
        for (int index = left; index <= right; index++) {
            sum += values[index];
        }
        return sum;
    }
}
