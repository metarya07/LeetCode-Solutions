/*
 * LeetCode Problem #1791: Find Center of Star Graph
 * URL: https://leetcode.com/problems/find-center-of-star-graph/
 * Solution #2 (java)
 * Status: Accepted
 * Runtime: 0 ms
 * Memory: 110.2 MB
 * Submission Date: 2026-12-31 03:58:14 UTC
 * Submission ID: 2228561582
 */

class Solution {
    public int findCenter(int[][] edges) {
        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]){
            return edges[0][0];
        }
        else{
            return edges[0][1];
        }
    }
}