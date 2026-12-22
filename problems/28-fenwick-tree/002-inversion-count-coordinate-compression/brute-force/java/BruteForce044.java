class BruteForce044 {
    public long inversionCount(int[] values) {
        long count = 0;

        for (int left = 0; left < values.length; left++) {
            for (int right = left + 1; right < values.length; right++) {
                if (values[left] > values[right]) {
                    count++;
                }
            }
        }
        return count;
    }
}
