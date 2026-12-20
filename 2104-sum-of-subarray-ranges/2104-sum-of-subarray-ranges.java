import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0;
        long sumMin = 0;

        Deque<Integer> stack = new ArrayDeque<>();

        // Contribution of each element as a subarray maximum
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] <= cur) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                int right = i - mid;
                sumMax += (long) nums[mid] * left * right;
            }
            stack.push(i);
        }

        stack.clear();

        // Contribution of each element as a subarray minimum
        for (int i = 0; i <= n; i++) {
            int cur = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (!stack.isEmpty() && nums[stack.peek()] >= cur) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? mid + 1 : mid - stack.peek();
                int right = i - mid;
                sumMin += (long) nums[mid] * left * right;
            }
            stack.push(i);
        }

        return sumMax - sumMin;
    }
}
