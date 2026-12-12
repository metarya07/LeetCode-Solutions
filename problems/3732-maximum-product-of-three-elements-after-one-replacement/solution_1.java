/*
 * LeetCode Problem #3732: Maximum Product of Three Elements After One Replacement
 * URL: https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 5
 * Memory: 96704000
 * Submission Date: 2026-12-12 04:49:12 UTC
 * Submission ID: 2215137097
 */

class Solution {
    public long maxProduct(int[] nums) {

        long mx = 0;
        long mx2 = 0;

        for (int x: nums){
            long v = Math.abs((long) x);
            if (v > mx){
                mx2 = mx;
                mx = v;
            } else if (v > mx2){
                mx2 = v;
            }
        }

        return mx * mx2 * 100000L;
        
    }
}