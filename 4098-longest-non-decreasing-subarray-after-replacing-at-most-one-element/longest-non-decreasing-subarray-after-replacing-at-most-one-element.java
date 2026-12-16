class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        // left[i]: length of longest non-decreasing subarray ending at i
        int[] left = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = (nums[i] >= nums[i - 1]) ? left[i - 1] + 1 : 1;
        }

        // right[i]: length of longest non-decreasing subarray starting at i
        int[] right = new int[n];
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = (nums[i] <= nums[i + 1]) ? right[i + 1] + 1 : 1;
        }

        int maxLen = 1;

        for (int i = 0; i < n; i++) {
            // Case 1: No replacement at i, just the subarray ending at i
            maxLen = Math.max(maxLen, left[i]);

            // Case 2: Extend subarray ending at i by modifying nums[i + 1]
            if (i + 1 < n) {
                maxLen = Math.max(maxLen, left[i] + 1);
            }

            // Case 3: Extend subarray starting at i by modifying nums[i - 1]
            if (i - 1 >= 0) {
                maxLen = Math.max(maxLen, right[i] + 1);
            }

            // Case 4: Replace nums[i] to merge left[i - 1] and right[i + 1]
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                maxLen = Math.max(maxLen, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return maxLen;
    }
}