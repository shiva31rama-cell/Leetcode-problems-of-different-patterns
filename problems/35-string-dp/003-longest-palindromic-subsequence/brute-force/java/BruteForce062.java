class BruteForce062 {
    public int longestPalindromeSubseq(String text) {
        return solve(text, 0, text.length() - 1);
    }

    private int solve(String text, int left, int right) {
        if (left > right) return 0;
        if (left == right) return 1;

        if (text.charAt(left) == text.charAt(right)) {
            return 2 + solve(text, left + 1, right - 1);
        }
        return Math.max(
            solve(text, left + 1, right),
            solve(text, left, right - 1)
        );
    }
}
