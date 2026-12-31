/*
 * LeetCode Problem #1791: Find Center of Star Graph
 * URL: https://leetcode.com/problems/find-center-of-star-graph/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 38 ms
 * Memory: 126.1 MB
 * Submission Date: 2026-12-31 03:57:44 UTC
 * Submission ID: 2228561349
 */

class Solution {

    public int findCenter(int[][] edges) {
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] edge : edges) {
            degree.put(edge[0], degree.getOrDefault(edge[0], 0) + 1);
            degree.put(edge[1], degree.getOrDefault(edge[1], 0) + 1);
        }

        for (int node : degree.keySet()) {
            if (degree.get(node) == edges.length) {
                return node;
            }
        }

        return -1;
    }
}