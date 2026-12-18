class Solution {
    public int countCompleteComponents(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int v = edges[i][0];
            int u = edges[i][1];

            adj.get(v).add(u);
            adj.get(u).add(v);
        }

        boolean[] vis = new boolean[n];
        boolean[] vis1 = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                int size = dfs(adj, i, vis);
                boolean isCom = helper(adj, i, vis1, size);
                if (isCom) ans++;
            }
        }
        return ans;
    }

    public int dfs(ArrayList<ArrayList<Integer>> adj, int i, boolean[] vis) {
        vis[i] = true;
        int count = 0;
        for (int ele : adj.get(i)) {
            if (!vis[ele]) {
                count += 1 + dfs(adj, ele, vis);
            }
        }
        return count;
    }

    public boolean helper(ArrayList<ArrayList<Integer>> adj, int i, boolean[] vis, int size) {
        vis[i] = true;
        if (adj.get(i).size() != size)
            return false;
        for (int ele : adj.get(i)) {
            if (!vis[ele]) {
                if(!helper(adj, ele, vis, size)) return false;
            }
        }
        return true;
    }
}