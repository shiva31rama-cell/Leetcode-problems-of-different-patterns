class BruteForce043 {
    public int rangeSum(int[] values, int left, int right) {
        int answer = 0;
        for (int index = left; index <= right; index++) {
            answer += values[index];
        }
        return answer;
    }
}
