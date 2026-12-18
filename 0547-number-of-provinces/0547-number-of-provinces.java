class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int u = 0; u < isConnected.length; u++) {
            for (int v = 0; v < isConnected.length; v++) {

                if (isConnected[u][v] == 1 && u != v) {
                    adj.get(u).add(v);
                }
            }
        }
        boolean[] vis = new boolean[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                ans++;
                dfs(adj, i, vis);
            }
        }
     return ans;
    }

    public void dfs(ArrayList<ArrayList<Integer>> adj, int i, boolean[] vis){
        vis[i] = true;
        for(int ele : adj.get(i)){
            if(!vis[ele]){
                dfs(adj, ele, vis);
            }
        }
    }
}