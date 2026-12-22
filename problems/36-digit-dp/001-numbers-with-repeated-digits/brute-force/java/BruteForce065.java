class BruteForce065 {
    public int numDupDigitsAtMostN(int n) {
        int repeated = 0;

        for (int value = 1; value <= n; value++) {
            boolean[] seen = new boolean[10];
            int current = value;
            boolean hasDuplicate = false;

            while (current > 0) {
                int digit = current % 10;
                if (seen[digit]) {
                    hasDuplicate = true;
                    break;
                }
                seen[digit] = true;
                current /= 10;
            }
            if (hasDuplicate) repeated++;
        }
        return repeated;
    }
}
