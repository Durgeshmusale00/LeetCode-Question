class Solution {
    public List<String> buildArray(int[] target, int n) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < target.length; i++) {
            set.add(target[i]);
        }

        List<String> lt = new ArrayList<>();
        int i = 0;
        int temp = 1;
        while (i < target.length) {
            lt.add("Push");

            if (!set.contains(temp)) {
                lt.add("Pop");
            } else {
                i++;
            }
            temp++;
        }
        return lt;
    }
}