class BruteForce064 {
    public boolean isInterleave(String first, String second, String target) {
        if (first.length() + second.length() != target.length()) return false;
        return solve(first, second, target, 0, 0);
    }

    private boolean solve(String first, String second, String target,
                          int i, int j) {
        int position = i + j;
        if (position == target.length()) return true;

        boolean fromFirst = i < first.length()
            && first.charAt(i) == target.charAt(position)
            && solve(first, second, target, i + 1, j);

        boolean fromSecond = j < second.length()
            && second.charAt(j) == target.charAt(position)
            && solve(first, second, target, i, j + 1);

        return fromFirst || fromSecond;
    }
}
