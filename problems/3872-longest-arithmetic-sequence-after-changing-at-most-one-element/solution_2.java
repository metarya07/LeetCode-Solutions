/*
 * LeetCode Problem #3872: Longest Arithmetic Sequence After Changing At Most One Element
 * URL: https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
 * Solution #2 (Java)
 * Status: Accepted
 * Runtime: 9
 * Memory: 145700000
 * Submission Date: 2026-12-17 01:26:33 UTC
 * Submission ID: 2218759565
 */

class Solution {
    public int longestArithmetic(int[] nums) {
        int ans = 0;
        int n = nums.length;
        int i = 1;
        while (true) {
            int start = i - 1;
            int d = nums[i] - nums[i - 1];
            i++;
            while (i < n && nums[i] - nums[i - 1] == d) {
                i++;
            }
            if (start >= 2 && nums[start] - nums[start - 2] == d * 2) {
                ans = Math.max(ans, i - start + 2);
            } else { 
                ans = Math.max(ans, i - Math.max(start - 1, 0));
            }

            if (i == n) {
                return ans;
            }
            if (i < n - 1 && nums[i + 1] - nums[i - 1] == d * 2) { 
                int j = i + 2;
                while (j < n && nums[j] - nums[j - 1] == d) {
                    j++;
                }
                ans = Math.max(ans, j - start); 
            } else { 
                ans = Math.max(ans, i - start + 1); 
            }
        }
    }
}