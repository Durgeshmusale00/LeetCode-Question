class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {

        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];
        int prev = 0;

        for (String log : logs) {

            String[] arr = log.split(":");

            int id = Integer.parseInt(arr[0]);
            String op = arr[1];
            int time = Integer.parseInt(arr[2]);

            if (op.equals("start")) {

                if (!st.isEmpty()) {
                    ans[st.peek()] += time - prev;
                }

                st.push(id);
                prev = time;

            } else {

                ans[st.pop()] += time - prev + 1;
                prev = time + 1;
            }
        }

        return ans;
    }
}