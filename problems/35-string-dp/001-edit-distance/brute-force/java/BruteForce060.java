class BruteForce060 {
    public int minDistance(String first, String second) {
        return solve(first, second, 0, 0);
    }

    private int solve(String first, String second, int i, int j) {
        if (i == first.length()) return second.length() - j;
        if (j == second.length()) return first.length() - i;

        if (first.charAt(i) == second.charAt(j)) {
            return solve(first, second, i + 1, j + 1);
        }

        int insert = 1 + solve(first, second, i, j + 1);
        int delete = 1 + solve(first, second, i + 1, j);
        int replace = 1 + solve(first, second, i + 1, j + 1);
        return Math.min(insert, Math.min(delete, replace));
    }
}
