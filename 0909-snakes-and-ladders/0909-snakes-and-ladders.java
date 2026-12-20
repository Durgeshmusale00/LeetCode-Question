
class Solution {
    public int snakesAndLadders(int[][] board) {
        int n = board.length;
        boolean[][] vis = new boolean[n][n];

        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        vis[n - 1][0] = true;

        int step = 0;

        while (!q.isEmpty()) {
            int sz = q.size();

            while (sz-- > 0) {
                int x = q.poll();

                if (x == n * n) {
                    return step;
                }

                for (int k = 1; k <= 6; k++) {
                    if (x + k > n * n) {
                        break;
                    }

                    int val = x + k;
                    int[] pos = getPosition(val, n);
                    int r = pos[0];
                    int c = pos[1];

                    // Take snake or ladder
                    if (board[r][c] != -1) {
                        val = board[r][c];
                    }

                    // Final destination
                    pos = getPosition(val, n);
                    r = pos[0];
                    c = pos[1];

                    if (vis[r][c]) continue;

                    vis[r][c] = true;
                    q.add(val);
                }
            }

            step++;
        }

        return -1;
    }

    public int[] getPosition(int val, int n) {
        int row = (val - 1) / n;
        int col = (val - 1) % n;

        if (row % 2 != 0) {
            col = n - 1 - col;
        }

        row = n - 1 - row;

        return new int[]{row, col};
    }
}
