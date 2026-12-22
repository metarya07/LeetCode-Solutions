/*
 * LeetCode Problem #3545: Minimum Deletions for At Most K Distinct Characters
 * URL: https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 4
 * Memory: 43260000
 * Submission Date: 2026-12-22 03:33:04 UTC
 * Submission ID: 2222236393
 */

class Solution {

    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            cnt[s.charAt(i) - 'a']++;
        }
        Arrays.sort(cnt);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += cnt[i];
        }
        return sum;
    }
}