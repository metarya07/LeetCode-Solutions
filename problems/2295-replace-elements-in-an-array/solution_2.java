/*
 * LeetCode Problem #2295: Replace Elements in an Array
 * URL: https://leetcode.com/problems/replace-elements-in-an-array/
 * Solution #2 (java)
 * Status: Accepted
 * Runtime: 16 ms
 * Memory: 123.8 MB
 * Submission Date: 2026-12-10 01:00:55 UTC
 * Submission ID: 2213531777
 */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        int[] map = new int[1000005];
        for (int i = 0; i < nums.length; i++) {
            map[nums[i]] = i+1;
        }

        for (int i = 0; i < operations.length; i++) {
            int idx = map[operations[i][0]];
            nums[idx-1] = operations[i][1];
            map[nums[idx-1]] = idx;
        }

        return nums;
    }
}