/*
 * LeetCode Problem #3842: Toggle Light Bulbs
 * URL: https://leetcode.com/problems/toggle-light-bulbs/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 3 ms
 * Memory: 46.1 MB
 * Submission Date: 2026-12-26 04:19:26 UTC
 * Submission ID: 2224899371
 */

class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        for (int i = 1; i <= 100; ++i) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}