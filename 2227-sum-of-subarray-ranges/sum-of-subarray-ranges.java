
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        long maxSum = 0;
        long minSum = 0;

        int[] stack = new int[n];
        int top;

        // Sum of subarray maximums
        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] < nums[i])) {

                int idx = stack[top--];

                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                maxSum += (long) nums[idx] *
                          (idx - left) * (right - idx);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        // Sum of subarray minimums
        top = -1;

        for (int i = 0; i <= n; i++) {
            while (top >= 0 &&
                   (i == n || nums[stack[top]] > nums[i])) {

                int idx = stack[top--];

                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                minSum += (long) nums[idx] *
                          (idx - left) * (right - idx);
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return maxSum - minSum;
    }
}
