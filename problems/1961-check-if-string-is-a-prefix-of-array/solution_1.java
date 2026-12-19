/*
 * LeetCode Problem #1961: Check If String Is a Prefix of Array
 * URL: https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 1
 * Memory: 42772000
 * Submission Date: 2026-12-19 05:34:41 UTC
 * Submission ID: 2220226675
 */

class Solution {

    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for (String word : words) {
            for (int j = 0; j < word.length(); j++) {
                if (i < n && word.charAt(j) == s.charAt(i)) {
                    ++i;
                } else {
                    // s ended early or the current character does not match
                    return false;
                }
            }
            if (i == n) {
                // The prefix condition is satisfied
                return true;
            }
        }
        // s still has characters left after all words have been traversed
        return false;
    }
}