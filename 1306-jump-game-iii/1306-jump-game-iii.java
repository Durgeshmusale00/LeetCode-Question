class Solution {
    public boolean canReach(int[] arr, int start) {
      if(start >= arr.length || start < 0 || arr[start] < 0) return false;

      if(arr[start] == 0) return true;

      int jump = arr[start];
      arr[start] = -jump;

      return canReach(arr, start-jump) || canReach(arr, start + jump); 
    }
}