class BruteForce037 {
    public int uniquePaths(int rows, int columns) {
        return countPaths(0, 0, rows, columns);
    }

    private int countPaths(int row, int column, int rows, int columns) {
        if (row >= rows || column >= columns) return 0;
        if (row == rows - 1 && column == columns - 1) return 1;

        return countPaths(row + 1, column, rows, columns)
            + countPaths(row, column + 1, rows, columns);
    }
}
