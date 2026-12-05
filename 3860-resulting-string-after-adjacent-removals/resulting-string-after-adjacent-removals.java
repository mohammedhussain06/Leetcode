
class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!st.isEmpty()) {
                char top = st.peek();

                // Check if characters are consecutive
                if (Math.abs(top - ch) == 1 || 
                    Math.abs(top - ch) == 25) {
                    st.pop();
                    continue;
                }
            }

            st.push(ch);
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : st) {
            ans.append(ch);
        }

        return ans.toString();
    }
}
