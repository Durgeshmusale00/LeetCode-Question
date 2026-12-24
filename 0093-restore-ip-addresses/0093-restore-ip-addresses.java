class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        helper(s, 0, sb, ans, 0);

        return ans;
    }

    public void helper(String s, int i, StringBuilder sb, List<String> ans, int dot) {

        if (dot == 4) {
            if (i == s.length()) {
                ans.add(sb.toString());
            }
            return;
        }

        for (int len = 1; len <= 3; len++) {

            // Check boundary
            if (i + len > s.length()) break;

            String str = s.substring(i, i + len);

            // Check leading zero
            if (str.length() > 1 && str.charAt(0) == '0') {
                break;
            }

            // Check valid IP range
            int num = Integer.parseInt(str);

            if (num > 255) break;

            int oldLength = sb.length();

            // Choose
            sb.append(str);

            if (dot < 3) {
                sb.append(".");
            }

            // Recursive call
            helper(s, i + len, sb, ans, dot + 1);

            // Backtrack
            sb.setLength(oldLength);
        }
    }
}