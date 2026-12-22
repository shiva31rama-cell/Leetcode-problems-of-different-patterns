import java.util.*;

class BruteForce034 {
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int columns = rows == 0 ? 0 : grid[0].length;
        int minutes = 0;

        while (true) {
            List<int[]> newlyRotten = new ArrayList<>();

            for (int row = 0; row < rows; row++) {
                for (int column = 0; column < columns; column++) {
                    if (grid[row][column] != 2) continue;

                    int[][] directions = {
                        {1, 0}, {-1, 0}, {0, 1}, {0, -1}
                    };
                    for (int[] direction : directions) {
                        int nextRow = row + direction[0];
                        int nextColumn = column + direction[1];

                        if (nextRow >= 0 && nextRow < rows
                            && nextColumn >= 0 && nextColumn < columns
                            && grid[nextRow][nextColumn] == 1) {
                            newlyRotten.add(new int[] {nextRow, nextColumn});
                        }
                    }
                }
            }

            if (newlyRotten.isEmpty()) break;
            for (int[] cell : newlyRotten) {
                grid[cell[0]][cell[1]] = 2;
            }
            minutes++;
        }

        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == 1) return -1;
            }
        }
        return minutes;
    }
}
