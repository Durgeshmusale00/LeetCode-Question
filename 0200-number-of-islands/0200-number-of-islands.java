class Solution {
    public int numIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int ans = 0;
        for(int i = 0;i<n;i++){
            for(int j = 0;j<m;j++){
                if(!vis[i][j] && grid[i][j] == '1'){
                    ans++;
                    helper(grid, i, j, vis);
                }
            }
        }
        return ans;
    }

    public void helper(char[][] grid, int i, int j, boolean[][] vis){
        vis[i][j] = true;

        int[] dr = {-1, 1, 0, 0}; // Up, Down, Left, Right
        int[] dc = {0, 0, -1, 1};

        for (int k = 0; k < 4; k++) {
            int r = j + dr[k];
            int c = i + dc[k];

            if (r >= 0 && r < grid[i].length && c >= 0 && c < grid.length && !vis[c][r] && grid[c][r] == '1') {
                helper(grid, c, r, vis);
            }
        } 
    }
}