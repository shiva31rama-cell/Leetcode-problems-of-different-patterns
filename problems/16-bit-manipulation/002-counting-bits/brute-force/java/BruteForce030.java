class BruteForce030 {
    public int[] countBits(int n) {
        int[] answer = new int[n + 1];

        for (int value = 0; value <= n; value++) {
            int current = value;
            int count = 0;
            while (current > 0) {
                count += current % 2;
                current /= 2;
            }
            answer[value] = count;
        }
        return answer;
    }
}
