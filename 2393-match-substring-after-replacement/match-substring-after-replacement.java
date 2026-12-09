
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        HashSet<String> set = new HashSet<>();

        for (char[] m : mappings) {
            set.add(m[0] + "" + m[1]);
        }

        for (int i = 0; i <= s.length() - sub.length(); i++) {

            boolean match = true;

            for (int j = 0; j < sub.length(); j++) {

                char a = sub.charAt(j);
                char b = s.charAt(i + j);

                if (a != b && !set.contains(a + "" + b)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}
