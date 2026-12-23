/*
 * LeetCode Problem #2262: Total Appeal of A String
 * URL: https://leetcode.com/problems/total-appeal-of-a-string/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 5 ms
 * Memory: 46.4 MB
 * Submission Date: 2026-12-23 02:32:43 UTC
 * Submission ID: 2222959878
 */

class Solution {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            ans += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return ans;
    }
}