
class Solution {
    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] original = new int[m][n];

        for (int i = 0; i < m; i++) {
            original[i] = grid[i].clone();
        }

        int ans = 0;

        // Normal pyramids
        for (int i = m - 2; i >= 0; i--) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 1) {
                    grid[i][j] = 1 + Math.min(
                        grid[i + 1][j - 1],
                        Math.min(grid[i + 1][j],
                                 grid[i + 1][j + 1])
                    );

                    ans += grid[i][j] - 1;
                }
            }
        }

        // Restore original grid
        for (int i = 0; i < m; i++) {
            grid[i] = original[i].clone();
        }

        // Inverse pyramids
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n - 1; j++) {

                if (grid[i][j] == 1) {
                    grid[i][j] = 1 + Math.min(
                        grid[i - 1][j - 1],
                        Math.min(grid[i - 1][j],
                                 grid[i - 1][j + 1])
                    );

                    ans += grid[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
