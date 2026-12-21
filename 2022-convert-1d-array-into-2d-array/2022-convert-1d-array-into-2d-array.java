class Solution {
    public int[][] construct2DArray(int[] nums, int m, int n) {
        if(n*m != nums.length){
            return new int[0][0];
        }
        int[][] ans = new int[m][n];
        int idx = 0;
        for(int c = 0;c<m;c++){
          for(int r = 0;r<n;r++){
            ans[c][r] = nums[idx++];
          }
        }
        return ans;
    }
}