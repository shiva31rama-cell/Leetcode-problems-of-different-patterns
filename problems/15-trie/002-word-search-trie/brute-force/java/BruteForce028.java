import java.util.*;

class BruteForce028 {
    private int rows;
    private int columns;
    private char[][] board;
    private boolean[][] visited;

    public List<String> findWords(char[][] inputBoard, String[] words) {
        board = inputBoard;
        rows = board.length;
        columns = rows == 0 ? 0 : board[0].length;
        List<String> found = new ArrayList<>();

        for (String word : words) {
            boolean exists = false;
            visited = new boolean[rows][columns];

            for (int row = 0; row < rows && !exists; row++) {
                for (int column = 0; column < columns && !exists; column++) {
                    exists = search(row, column, word, 0);
                }
            }
            if (exists && !found.contains(word)) found.add(word);
        }
        return found;
    }

    private boolean search(int row, int column, String word, int index) {
        if (index == word.length()) return true;
        if (row < 0 || row >= rows || column < 0 || column >= columns) return false;
        if (visited[row][column] || board[row][column] != word.charAt(index)) return false;

        visited[row][column] = true;
        boolean found = search(row + 1, column, word, index + 1)
            || search(row - 1, column, word, index + 1)
            || search(row, column + 1, word, index + 1)
            || search(row, column - 1, word, index + 1);
        visited[row][column] = false;
        return found;
    }
}
