class Solution {
    int[][] dir = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };
    public boolean containsCycle(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        boolean[][] vis = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (!vis[i][j]) {
                    if (helper(grid, i, j, -1, -1, vis))
                        return true;
                }
            }
        }

        return false;
    }

    public boolean helper(char[][] grid, int i, int j, int pi, int pj, boolean[][] vis) {

        vis[i][j] = true;

        for (int[] d : dir) {

            int r = i + d[0];
            int c = j + d[1];

            // Boundary check
            if (r < 0 || c < 0 ||
                    r >= grid.length || c >= grid[0].length)
                continue;

            // Different character
            if (grid[r][c] != grid[i][j])
                continue;

            // Skip parent
            if (r == pi && c == pj)
                continue;

            // Visited neighbour means cycle
            if (vis[r][c])
                return true;

            // DFS traversal
            if (helper(grid, r, c, i, j, vis))
                return true;
        }

        return false;
    }
}