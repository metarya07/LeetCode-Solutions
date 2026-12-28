/*
 * LeetCode Problem #3964: Minimum Lights to Illuminate a Road
 * URL: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 10 ms
 * Memory: 193.5 MB
 * Submission Date: 2026-12-28 03:33:52 UTC
 * Submission ID: 2226290081
 */

class Solution {

    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)] += 1;
                diff[Math.min(n, i + v + 1)] -= 1;
            }
        }
        diff[n] += 1;

        int isLit = 0,
            len = 0;
        int ans = 0;
        for (int i = 0; i <= n; i++) {
            isLit += diff[i];

            if (isLit > 0) {
                ans += (len + 2) / 3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}