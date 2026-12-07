/*
 * LeetCode Problem #2086: Minimum Number of Food Buckets to Feed the Hamsters
 * URL: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 5
 * Memory: 45744000
 * Submission Date: 2026-12-07 02:43:57 UTC
 * Submission ID: 2211129269
 */

class Solution {

    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (hamsters.charAt(i) == 'H') {
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    ++ans;
                    // Skip the next two positions.
                    i += 2;
                } else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    ++ans;
                } else {
                    return -1;
                }
            }
        }
        return ans;
    }
}