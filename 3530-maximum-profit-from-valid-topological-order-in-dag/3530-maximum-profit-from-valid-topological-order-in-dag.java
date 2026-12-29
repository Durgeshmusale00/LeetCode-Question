class Solution {
    private int n;
    private int[] score, memo;
    private List<Integer>[] par;

    public int maxProfit(int n, int[][] edges, int[] score) {
        this.n = n;
        this.score = score;
        par = new List[n];
        for (int i = 0; i < n; i++) par[i] = new ArrayList<>();
        for (int[] e : edges) par[e[1]].add(e[0]);
        memo = new int[1 << n];
        Arrays.fill(memo, -1);
        return dfs(0, 1);
    }

    private int dfs(int used, int pos) {
        if (pos > n) return 0;
        if (memo[used] != -1) return memo[used];
        int best = 0;
        for (int i = 0; i < n; i++) {
            if ((used >> i & 1) == 1) continue;
            boolean ready = true;
            for (int p : par[i]) {
                if ((used >> p & 1) == 0) { ready = false; break; }
            }
            if (ready) best = Math.max(best, score[i] * pos + dfs(used | 1 << i, pos + 1));
        }
        return memo[used] = best;
    }
}