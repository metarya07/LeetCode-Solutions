/*
 * LeetCode Problem #3983: Subsequence After One Replacement
 * URL: https://leetcode.com/problems/subsequence-after-one-replacement/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 11 ms
 * Memory: 47.5 MB
 * Submission Date: 2026-12-11 02:11:39 UTC
 * Submission ID: 2214337791
 */

class Solution {

    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(),
            m = t.length();
        if (n > m) {
            return false;
        }

        int a = -1;
        int b = -1;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            while (b + 1 < m && t.charAt(b + 1) != ch) {
                b++;
            }
            b = Math.min(a + 1, b + 1);

            while (a + 1 < m && t.charAt(a + 1) != ch) {
                a++;
            }
            a++;

            if (b >= m) {
                return false;
            }
        }

        return true;
    }
}