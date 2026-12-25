class Solution {
    public boolean canReach(int[] arr, int start) {
    int n = arr.length;
    Queue<Integer> q = new LinkedList<>();
    boolean[] vis = new boolean[n];
    q.add(start);
    while(!q.isEmpty()){
        int sz = q.size();
        for(int i = 0;i<sz;i++){
            int node = q.poll();

            //plus
            int plus = node + arr[node];
            if(plus < arr.length && plus >= 0 && !vis[plus]){
                q.add(plus);
                vis[plus] = true;
                if(arr[plus] == 0) return true;
            } 

            //minus
            int minus = node - arr[node];
            if(minus >= 0 && minus < arr.length && !vis[minus]) {
                q.add(minus);
                vis[minus] = true;
                if(arr[minus] == 0) return true;
            }
        }
    } 
    return false;
    }
}