class Solution {
    public int minJumps(int[] arr) {
    int n = arr.length;
    if(n <= 1) return 0;
    Map<Integer, List<Integer>> mp = new HashMap<>();

    for (int i = 0; i < arr.length; i++) {
       mp.computeIfAbsent(arr[i], k -> new ArrayList<>()).add(i);
    }

    boolean[] vis = new boolean[n]; 
    Queue<Integer> q = new LinkedList<>();
    q.add(0);
    vis[0] = true;
    int ans = 0;
    while(!q.isEmpty()){
        ans++;
        int sz = q.size();

        for(int i =0;i<sz;i++){
            int node = q.poll();

           if(node - 1 >= 0 && mp.containsKey(arr[node-1])){
            q.add(node-1);
           }

           if(node + 1 < n && mp.containsKey(arr[node + 1])){
               if(node+1 == n-1) return ans;
               q.add(node + 1);
           }

           if(mp.containsKey(arr[node])){
            for(int ele : mp.get(arr[node])){
                if(ele != node){
                    if(ele == n-1) return ans;
                    q.add(ele);
                }
            }
           }
           mp.remove(arr[node]);

        }
    }
    return ans;
    }
}