class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> st = new HashSet<>();
        for (int i = 0; i < deadends.length; i++) {
            st.add(deadends[i]);
        }

        if (st.contains("0000"))
            return -1;
        if (target.equals("0000"))
            return 0;

        int size = 0;
        Queue<String> q = new LinkedList<>();
        q.add("0000");
        st.add("0000");
        while (!q.isEmpty()) {
            int sz = q.size();
            size++;

            for (int i = 0; i < sz; i++) {
                int temp = 0;
                String node = q.poll();

                while (temp < node.length()) {
                    char ch = node.charAt(temp);

                    char incre = (ch == '9') ? '0' : (char) (ch + 1);
                    String nextUp = node.substring(0, temp) + incre + node.substring(temp + 1);

                    if (!st.contains(nextUp)) {
                        if (nextUp.equals(target))
                            return size;
                        q.add(nextUp);
                        st.add(nextUp);
                    }

                    char decre = (ch == '0') ? '9' : (char) (ch - 1);
                    String nextDown = node.substring(0, temp) + decre + node.substring(temp + 1);

                    if (!st.contains(nextDown)) {
                        if (nextDown.equals(target))
                            return size;
                        q.add(nextDown);
                        st.add(nextDown);
                    }

                    temp++;
                }
            }
        }
        return -1;
    }
}
