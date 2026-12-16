
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n; 
        int[] pre = new int[n];
        int[] suff = new int[n];
        pre[0] = 1;
        suff[n - 1] = 1;
        int max = 1;
        for (int i = 1; i < n; i++) {
            pre[i] = (nums[i - 1] <= nums[i]) ? pre[i - 1] + 1 : 1;
            max = Math.max(max, pre[i]);
        }
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1]) ? suff[i + 1] + 1 : 1;
        }
        if (max == n) return n;
        for (int i = 0; i < n; i++) {
            int left = (i > 0) ? pre[i - 1] : 0;
            int right = (i < n - 1) ? suff[i + 1] : 0;

            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                max = Math.max(max, left + 1 + right);
            } else {
                max = Math.max(max, Math.max(left, right) + 1);
            }
        }
        return max;
    }
}
