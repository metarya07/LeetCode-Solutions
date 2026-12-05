/*
 * LeetCode Problem #3561: Resulting String After Adjacent Removals
 * URL: https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 79
 * Memory: 47616000
 * Submission Date: 2026-12-05 03:29:50 UTC
 * Submission ID: 2209686552
 */

class Solution {

    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (st.length() > 0) {
                int d = Math.abs(st.charAt(st.length() - 1) - c);
                if (d == 1 || d == 25) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}