/*
 * LeetCode Problem #672: Bulb Switcher II
 * URL: https://leetcode.com/problems/bulb-switcher-ii/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 0 ms
 * Memory: 41.7 MB
 * Submission Date: 2026-12-25 04:39:40 UTC
 * Submission ID: 2224328244
 */

class Solution {
    public int flipLights(int n, int m) {
        Set<Integer> seen = new HashSet();
        n = Math.min(n, 6);
        int shift = Math.max(0, 6-n);
        for (int cand = 0; cand < 16; ++cand) {
            int bcount = Integer.bitCount(cand);
            if (bcount % 2 == m % 2 && bcount <= m) {
                int lights = 0;
                if (((cand >> 0) & 1) > 0) lights ^= 0b111111 >> shift;
                if (((cand >> 1) & 1) > 0) lights ^= 0b010101 >> shift;
                if (((cand >> 2) & 1) > 0) lights ^= 0b101010 >> shift;
                if (((cand >> 3) & 1) > 0) lights ^= 0b100100 >> shift;
                seen.add(lights);
            }
        }
        return seen.size();
    }
}