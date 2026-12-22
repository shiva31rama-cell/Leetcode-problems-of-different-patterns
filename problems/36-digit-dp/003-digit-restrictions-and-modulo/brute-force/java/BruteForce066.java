class BruteForce066 {
    public int countNumbers(int limit, int[] allowedDigits,
                           int modulus, int targetRemainder) {
        boolean[] allowed = new boolean[10];
        for (int digit : allowedDigits) allowed[digit] = true;

        int count = 0;
        for (int value = 0; value <= limit; value++) {
            if (value % modulus != targetRemainder) continue;

            int current = value;
            boolean valid = true;
            if (current == 0) {
                valid = allowed[0];
            }
            while (current > 0) {
                int digit = current % 10;
                if (!allowed[digit]) {
                    valid = false;
                    break;
                }
                current /= 10;
            }
            if (valid) count++;
        }
        return count;
    }
}
