class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
    HashMap<Integer, Integer> mp = new HashMap<>();
    for(int i = 0;i<mat.length;i++){
        int one = 0;
        for(int j = 0;j<mat[i].length;j++){
          if(mat[i][j] == 1) one++;
        }
        mp.put(i, one);
    }  

   
   List<Integer> rows = new ArrayList<>(mp.keySet());
        rows.sort((a, b) -> {
            if (!mp.get(a).equals(mp.get(b))) {
                return mp.get(a) - mp.get(b); 
            }
            return a - b; 
        });

        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = rows.get(i);
        }
        
        return result;

    }
}