class Solution {
    public String kthDistinct(String[] arr, int k) {
    HashMap<String, Integer> mp = new HashMap<>();
    for(int i = 0;i<arr.length;i++){
        String temp = arr[i];
        mp.put(temp, mp.getOrDefault(temp, 0) + 1);
    }  

    int i = 0;
    while(k >= 0 && i < arr.length){
       if(mp.get(arr[i]) <= 1 && k == 1){
           return arr[i];
       }if(mp.get(arr[i]) <= 1){
        k--;
       }
       i++;
       }
    return "";
    }
}