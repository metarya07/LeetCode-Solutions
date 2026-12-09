/*
 * LeetCode Problem #2301: Match Substring After Replacement
 * URL: https://leetcode.com/problems/match-substring-after-replacement/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 493
 * Memory: 46932000
 * Submission Date: 2026-12-09 11:16:41 UTC
 * Submission ID: 2213113062
 */

class Solution {

    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        Map<Character, Set<Character>> mapping = new HashMap<>();
        for (char[] p : mappings) {
            mapping.computeIfAbsent(p[0], c -> new HashSet<>()).add(p[1]);
        }
        for (int i = 0; i < n - m + 1; i++) {
            for (int j = 0; j < m; j++) {
                if (
                    s.charAt(i + j) != sub.charAt(j) &&
                    (!mapping.containsKey(sub.charAt(j)) ||
                        !mapping.get(sub.charAt(j)).contains(s.charAt(i + j)))
                ) {
                    break;
                }
                if (j == m - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}