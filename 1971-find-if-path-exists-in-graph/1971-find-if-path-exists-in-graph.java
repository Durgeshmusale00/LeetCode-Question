class Solution {
    private boolean flag = false;
    public boolean validPath(int n, int[][] mat, int source, int destination) {
        if(source == destination) return true;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < mat.length; i++) {
            int u = mat[i][0];
            int v = mat[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u); // Makes it bi-directional
        }
        boolean[] vis = new boolean[n];
         dfs(adj, vis, source, destination);
         return flag;
    }

    public void dfs(ArrayList<ArrayList<Integer>> edges, boolean[] vis, int i, int destination) {
        //mark as the visited 
        if(flag) return;
        vis[i] = true;
        for (int ele : edges.get(i)) {
            if (!vis[ele] && ele != destination) {
                dfs(edges, vis, ele, destination);
            }else if(ele == destination){
                flag = true;
            }
        }
    }
}