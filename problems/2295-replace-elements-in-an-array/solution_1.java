/*
 * LeetCode Problem #2295: Replace Elements in an Array
 * URL: https://leetcode.com/problems/replace-elements-in-an-array/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 38 ms
 * Memory: 142.3 MB
 * Submission Date: 2026-12-10 01:00:31 UTC
 * Submission ID: 2213531675
 */

class Solution {

    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < n; i++) {
            pos.put(nums[i], i);
        }

        for (int[] op : operations) {
            int x = op[0],
                y = op[1];
            int index = pos.get(x);
            nums[index] = y;
            pos.remove(x);
            pos.put(y, index);
        }

        return nums;
    }
}