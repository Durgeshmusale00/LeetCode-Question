class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
    int n = rooms.size();
    boolean[] vis = new boolean[n];
    Arrays.fill(vis, false);
    helper(rooms, vis, 0);
    for(int i = 0;i<vis.length;i++){
        if(vis[i] == false){
            return false;
        }
    }
    return true;
    }

    public void helper(List<List<Integer>> rooms, boolean[] vis, int i){
        vis[i] = true;

        for(int num : rooms.get(i)){
            if(vis[num] != true){
                helper(rooms, vis, num);
            }
        }
    }

}