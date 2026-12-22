class BruteForce042 {
    public int[] queryMinMax(int[] values, int left, int right) {
        int minimum = Integer.MAX_VALUE;
        int maximum = Integer.MIN_VALUE;

        for (int index = left; index <= right; index++) {
            minimum = Math.min(minimum, values[index]);
            maximum = Math.max(maximum, values[index]);
        }
        return new int[] { minimum, maximum };
    }
}
