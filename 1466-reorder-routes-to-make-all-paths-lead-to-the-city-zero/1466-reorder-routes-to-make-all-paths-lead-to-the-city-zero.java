
class Solution {
    public int minReorder(int n, int[][] edge) {

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Build adjacency list
        for (int i = 0; i < edge.length; i++) {

            int u = edge[i][0];
            int v = edge[i][1];

            adj.get(u).add(new int[]{v, 1});
            adj.get(v).add(new int[]{u, 0});
        }

        boolean[] vis = new boolean[n];

        int ans = 0;

        Queue<Integer> q = new LinkedList<>();

        q.add(0);
        vis[0] = true;

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int[] arr : adj.get(node)) {

                int u = arr[0];
                int v = arr[1];

                if (vis[u]) continue;

                ans += v;
                vis[u] = true;

                q.add(u);
            }
        }

        return ans;
    }
}
