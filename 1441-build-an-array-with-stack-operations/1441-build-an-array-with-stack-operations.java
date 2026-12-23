import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ops = new ArrayList<>();
        int idx = 0;

        for (int i = 1; i <= n && idx < target.length; i++) {
            ops.add("Push");
            if (i == target[idx]) {
                idx++;
            } else {
                ops.add("Pop");
            }
        }

        return ops;
    }
}