/*
 * LeetCode Problem #2053: Kth Distinct String in an Array
 * URL: https://leetcode.com/problems/kth-distinct-string-in-an-array/
 * Solution #1 (Java)
 * Status: Accepted
 * Runtime: 135
 * Memory: 45556000
 * Submission Date: 2026-12-30 04:12:18 UTC
 * Submission ID: 2227829969
 */

class Solution {

    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        List<String> distinctStrings = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String currentString = arr[i];
            boolean isDistinct = true;
            for (int j = 0; j < n; j++) {
                if (j == i) continue;
                if (arr[j].equals(currentString)) {
                    isDistinct = false;
                    break;
                }
            }
            if (isDistinct) {
                distinctStrings.add(currentString);
            }
        }
        if (distinctStrings.size() < k) {
            return "";
        }

        return distinctStrings.get(k - 1);
    }
}