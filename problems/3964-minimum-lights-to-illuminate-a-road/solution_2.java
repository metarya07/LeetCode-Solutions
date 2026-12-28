/*
 * LeetCode Problem #3964: Minimum Lights to Illuminate a Road
 * URL: https://leetcode.com/problems/minimum-lights-to-illuminate-a-road/
 * Solution #2 (Java)
 * Status: Accepted
 * Runtime: 7
 * Memory: 193152000
 * Submission Date: 2026-12-28 03:35:45 UTC
 * Submission ID: 2226290766
 */

class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int activeBulbs = 0;
        int additionalBulbs = 0;
        int i = 0;

        while (i < n) {
            activeBulbs += diff[i];

            if (activeBulbs == 0) {
                additionalBulbs++;
                if (i + 1 < n) {
                    activeBulbs += diff[i + 1];
                }
                if (i + 2 < n) {
                    activeBulbs += diff[i + 2];
                }
                i += 3;
            } else {
                i++;
            }
        }

        return additionalBulbs;
    }
}