class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
    HashMap<Integer, Integer> mp = new HashMap<>();
    int n = bulbs.size();
    for(int i = 0;i<n;i++){
        int num = bulbs.get(i);
         mp.put(num, mp.getOrDefault(num, 0) + 1);
    } 

    List<Integer> ans = new ArrayList<>();
        for (int bulb : mp.keySet()) {
            if (mp.get(bulb) % 2 != 0) {
                ans.add(bulb);
            }
        }

        Collections.sort(ans);
        return ans;
    }
}