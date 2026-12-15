class Solution {
    public int[] twoSum(int[] nums, int target) {
       int[] ans = {-1,-1};
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            for(int j = 0;j<i;j++){
                if(nums[i] + nums[j] == target){
                    ans[0] = i;
                    ans[1] = j;
                    count++;
                    return  ans;
                }
            }
        }
        return ans;
    }
}