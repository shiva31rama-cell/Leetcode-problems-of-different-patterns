class BruteForce045 {
    public int rectangleSum(int[][] matrix, int row1, int column1,
                            int row2, int column2) {
        int sum = 0;
        for (int row = row1; row <= row2; row++) {
            for (int column = column1; column <= column2; column++) {
                sum += matrix[row][column];
            }
        }
        return sum;
    }

    public void update(int[][] matrix, int row, int column, int value) {
        matrix[row][column] = value;
    }
}
