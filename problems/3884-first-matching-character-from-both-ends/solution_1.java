/*
 * LeetCode Problem #3884: First Matching Character From Both Ends
 * URL: https://leetcode.com/problems/first-matching-character-from-both-ends/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 1 ms
 * Memory: 42.8 MB
 * Submission Date: 2026-12-04 02:36:04 UTC
 * Submission ID: 2208994535
 */

class Solution {

    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i <= n / 2; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}