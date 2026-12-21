/*
 * LeetCode Problem #2060: Check if an Original String Exists Given Two Encoded Strings
 * URL: https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/
 * Solution #2 (Java)
 * Status: Accepted
 * Runtime: 40
 * Memory: 127324000
 * Submission Date: 2026-12-21 05:09:50 UTC
 * Submission ID: 2221573306
 */

class Solution {
    private static final int OFFSET = 999;

    public boolean possiblyEquals(String s1, String s2) {
        boolean[][][] visited = new boolean[s1.length() + 1][s2.length() + 1][2 * OFFSET + 1];
        return match(s1, s2, 0, 0, 0, visited);
    }

    private boolean match(String first, String second, int i, int j, int difference,
            boolean[][][] visited) {
        if (i == first.length() && j == second.length()) {
            return difference == 0;
        }
        if (visited[i][j][difference + OFFSET]) {
            return false;
        }
        visited[i][j][difference + OFFSET] = true;

        if (difference <= 0 && i < first.length() && digit(first.charAt(i))) {
            int count = 0;
            for (int end = i; end < first.length() && digit(first.charAt(end)); end++) {
                count = 10 * count + first.charAt(end) - '0';
                if (match(first, second, end + 1, j, difference + count, visited)) {
                    return true;
                }
            }
        }
        if (difference >= 0 && j < second.length() && digit(second.charAt(j))) {
            int count = 0;
            for (int end = j; end < second.length() && digit(second.charAt(end)); end++) {
                count = 10 * count + second.charAt(end) - '0';
                if (match(first, second, i, end + 1, difference - count, visited)) {
                    return true;
                }
            }
        }

        if (difference < 0 && i < first.length() && !digit(first.charAt(i))) {
            return match(first, second, i + 1, j, difference + 1, visited);
        }
        if (difference > 0 && j < second.length() && !digit(second.charAt(j))) {
            return match(first, second, i, j + 1, difference - 1, visited);
        }
        return difference == 0 && i < first.length() && j < second.length()
                && !digit(first.charAt(i)) && first.charAt(i) == second.charAt(j)
                && match(first, second, i + 1, j + 1, 0, visited);
    }

    private boolean digit(char value) {
        return value >= '0' && value <= '9';
    }
}