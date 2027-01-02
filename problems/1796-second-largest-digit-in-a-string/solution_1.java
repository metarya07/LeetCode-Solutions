/*
 * LeetCode Problem #1796: Second Largest Digit in a String
 * URL: https://leetcode.com/problems/second-largest-digit-in-a-string/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 2
 * Memory: 42816000
 * Submission Date: 2027-01-02 11:50:21 UTC
 * Submission ID: 2230204547
 */

class Solution {

    public int secondHighest(String s) {
        int first = -1,
            second = -1;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                int num = c - '0';
                if (num > first) {
                    second = first;
                    first = num;
                } else if (num < first && num > second) {
                    second = num;
                }
            }
        }
        return second;
    }
}