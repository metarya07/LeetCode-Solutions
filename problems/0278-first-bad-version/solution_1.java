/*
 * LeetCode Problem #278: First Bad Version
 * URL: https://leetcode.com/problems/first-bad-version/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 14
 * Memory: 41912000
 * Submission Date: 2027-01-01 04:56:04 UTC
 * Submission ID: 2229215624
 */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int res = 0;

        for (int i = 30; i >= 0; i--) {
            res |= 1 << i;
            if (res > n || isBadVersion(res))
                res ^= 1 << i;
        }

        return ++res;
    }
}