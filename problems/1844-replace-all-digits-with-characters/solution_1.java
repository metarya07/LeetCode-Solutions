/*
 * LeetCode Problem #1844: Replace All Digits with Characters
 * URL: https://leetcode.com/problems/replace-all-digits-with-characters/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 0 ms
 * Memory: 42.4 MB
 * Submission Date: 2026-12-13 01:55:23 UTC
 * Submission ID: 2215741023
 */

class Solution {

    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for (int i = 1; i < arr.length; i += 2) {
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        return new String(arr);
    }
}