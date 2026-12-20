/*
 * LeetCode Problem #2104: Sum of Subarray Ranges
 * URL: https://leetcode.com/problems/sum-of-subarray-ranges/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 16
 * Memory: 46092000
 * Submission Date: 2026-12-20 01:23:42 UTC
 * Submission ID: 2220834242
 */

class Solution {

    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; ++left) {
            int minVal = nums[left], maxVal = nums[left];
            for (int right = left; right < n; ++right) {
                minVal = Math.min(minVal, nums[right]);
                maxVal = Math.max(maxVal, nums[right]);
                answer += maxVal - minVal;
            }
        }
        return answer;
    }
}