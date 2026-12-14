class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int total = 0;

        // 1. Count normal pyramids (apex at (r, c), expanding downward)
        int[][] dp = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                        int minBelow = Math.min(
                            dp[r + 1][c - 1],
                            Math.min(dp[r + 1][c], dp[r + 1][c + 1])
                        );
                        dp[r][c] = 1 + minBelow;
                    } else {
                        dp[r][c] = 1;
                    }
                    total += dp[r][c] - 1;
                }
            }
        }

        // 2. Count inverse pyramids (apex at (r, c), expanding upward)
        int[][] inv = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 1) {
                    if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                        int minAbove = Math.min(
                            inv[r - 1][c - 1],
                            Math.min(inv[r - 1][c], inv[r - 1][c + 1])
                        );
                        inv[r][c] = 1 + minAbove;
                    } else {
                        inv[r][c] = 1;
                    }
                    total += inv[r][c] - 1;
                }
            }
        }

        return total;
    }
}
