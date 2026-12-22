class BruteForce063 {
    public int numDistinct(String source, String target) {
        return count(source, target, 0, 0);
    }

    private int count(String source, String target, int i, int j) {
        if (j == target.length()) return 1;
        if (i == source.length()) return 0;

        int ways = count(source, target, i + 1, j);
        if (source.charAt(i) == target.charAt(j)) {
            ways += count(source, target, i + 1, j + 1);
        }
        return ways;
    }
}
