class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans = 0;
        for (int i = 0; i < nums.length; i++) {
            double mx = nums[i];
            double mn = nums[i];
            for (int j = i; j < nums.length; j++) {
                //for check the minimum 
                if(nums[j] < mn){
                    mn = nums[j];
                }
                
                // for the check the maximum
                if(nums[j] > mx){
                    mx = nums[j];
                }
                 ans+=mx/mn;
            }
           
        }
        return ans;
    }
}