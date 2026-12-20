import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Subtract the sum of subarray minimums
        for (int right = 0; right <= n; right++) {

            while (!stack.isEmpty() && (right == n || nums[stack.peek()] >= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer -= (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(right);
        }

        stack.clear();

        // 2. Add the sum of subarray maximums
        for (int right = 0; right <= n; right++) {
            // Use '<=' here to handle duplicate maximums correctly.
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] <= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer += (long) nums[mid] * (mid - left) * (right - mid);
            }
            stack.push(right);
        }

        return answer;
    }
}