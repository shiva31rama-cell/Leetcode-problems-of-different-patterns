class BruteForce017 {
    private int rows;
    private int columns;
    private boolean[][] visited;
    private final int[][] directions = {
        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
    };

    public int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        rows = grid.length;
        columns = grid[0].length;
        visited = new boolean[rows][columns];

        int count = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (grid[row][column] == '1' && !visited[row][column]) {
                    count++;
                    floodFill(grid, row, column);
                }
            }
        }
        return count;
    }

    private void floodFill(char[][] grid, int row, int column) {
        if (row < 0 || row >= rows || column < 0 || column >= columns) return;
        if (grid[row][column] != '1' || visited[row][column]) return;

        visited[row][column] = true;
        for (int[] direction : directions) {
            floodFill(grid, row + direction[0], column + direction[1]);
        }
    }
}
