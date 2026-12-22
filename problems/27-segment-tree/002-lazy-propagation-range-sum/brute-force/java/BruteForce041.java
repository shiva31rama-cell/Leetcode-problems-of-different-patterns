class BruteForce041 {
    public void addToRange(int[] values, int left, int right, int delta) {
        for (int index = left; index <= right; index++) {
            values[index] += delta;
        }
    }

    public int sumRange(int[] values, int left, int right) {
        int sum = 0;
        for (int index = left; index <= right; index++) {
            sum += values[index];
        }
        return sum;
    }
}
