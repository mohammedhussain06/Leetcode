import java.util.HashMap;
import java.util.Map;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freqMap = new HashMap<>();
        
        // Step 1: Count occurrences of each string
        for (String s : arr) {
            freqMap.put(s, freqMap.getOrDefault(s, 0) + 1);
        }
        
        // Step 2: Find the kth string with a count of 1
        for (String s : arr) {
            if (freqMap.get(s) == 1) {
                k--;
                if (k == 0) {
                    return s;
                }
            }
        }
        
        // Fewer than k distinct strings exist
        return "";
    }
}