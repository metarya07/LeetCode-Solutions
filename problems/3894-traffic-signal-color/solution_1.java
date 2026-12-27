/*
 * LeetCode Problem #3894: Traffic Signal Color
 * URL: https://leetcode.com/problems/traffic-signal-color/
 * Solution #1 (java)
 * Status: Accepted
 * Runtime: 1 ms
 * Memory: 43 MB
 * Submission Date: 2026-12-27 03:13:25 UTC
 * Submission ID: 2225581105
 */

class Solution {

    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        }
        if (timer == 30) {
            return "Orange";
        }
        if (timer > 30 && timer <= 90) {
            return "Red";
        }
        return "Invalid";
    }
}