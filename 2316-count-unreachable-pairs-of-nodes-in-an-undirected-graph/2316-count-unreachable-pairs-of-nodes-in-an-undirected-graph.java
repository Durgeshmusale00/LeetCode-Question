class Solution {
    public long countPairs(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] vis = new boolean[n];
        long ans = 0;
        long remaining = n;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                long visN = helper(adj, i, vis);
                remaining -= visN;
                ans += visN * remaining;
            }
        }
        return ans;
    }

    public int helper(ArrayList<ArrayList<Integer>> adj, int i, boolean[] vis) {
        vis[i] = true;

        int node = 1;
        for (int ele : adj.get(i)) {
            if (!vis[ele]) {
                node += helper(adj, ele, vis);
            }
        }
        return node;
    }
}