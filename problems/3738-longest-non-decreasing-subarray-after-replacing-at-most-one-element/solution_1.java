/*
 * LeetCode Problem #3738: Longest Non-Decreasing Subarray After Replacing at Most One Element
 * URL: https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 7
 * Memory: 123376000
 * Submission Date: 2026-12-16 01:19:37 UTC
 * Submission ID: 2218021064
 */

class Solution {

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1,
            pre = 0;
        int l = 0;
        while (l < n) {
            int r = l;
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }
            int length = r - l + 1;
            ans = Math.max(ans, Math.min(n, length + 1));
            if (
                l > 0 &&
                (pre == 1 ||
                    length == 1 ||
                    nums[l - 2] <= nums[l] ||
                    nums[l - 1] <= nums[l + 1])
            ) {
                ans = Math.max(ans, pre + length);
            }
            pre = length;
            l = r + 1;
        }
        return ans;
    }
}