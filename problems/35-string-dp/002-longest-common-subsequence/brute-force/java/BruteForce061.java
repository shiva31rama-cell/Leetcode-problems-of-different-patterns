class BruteForce061 {
    public int longestCommonSubsequence(String first, String second) {
        return solve(first, second, 0, 0);
    }

    private int solve(String first, String second, int i, int j) {
        if (i == first.length() || j == second.length()) return 0;

        if (first.charAt(i) == second.charAt(j)) {
            return 1 + solve(first, second, i + 1, j + 1);
        }
        return Math.max(
            solve(first, second, i + 1, j),
            solve(first, second, i, j + 1)
        );
    }
}
