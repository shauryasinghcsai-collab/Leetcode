class Solution {
    public int countPyramids(int[][] grid) {
        return count(grid) + count(reverseRows(grid));
    }

    private int count(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        int result = 0;

        // Copy the original grid into a fresh DP table
        for (int i = 0; i < rows; i++) {
            dp[i] = grid[i].clone();
        }

        // Bottom-up DP: dp[i][j] stores the max height of an upright pyramid with apex at (i, j)
        for (int i = rows - 2; i >= 0; i--) {
            for (int j = 1; j < cols - 1; j++) {
                if (dp[i][j] == 1 && dp[i + 1][j] > 0) {
                    dp[i][j] = Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]) + 1;
                    result += dp[i][j] - 1;
                }
            }
        }

        return result;
    }

    // Flipping the grid vertically turns inverse pyramids into upright ones
    private int[][] reverseRows(int[][] grid) {
        int rows = grid.length;
        int[][] reversed = new int[rows][];
        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i];
        }
        return reversed;
    }
}