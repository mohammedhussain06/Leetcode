class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // Check if the concatenated prefix matches s
            if (sb.length() == s.length()) {
                return sb.toString().equals(s);
            }
            
            // If the length already exceeds s, s cannot be a prefix string
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}