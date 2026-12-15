/*
 * LeetCode Problem #1992: Find All Groups of Farmland
 * URL: https://leetcode.com/problems/find-all-groups-of-farmland/
 * Solution #2 (Java)
 * Status: Accepted
 * Runtime: 3
 * Memory: 90208000
 * Submission Date: 2026-12-15 02:02:13 UTC
 * Submission ID: 2217256814
 */


class Solution {
    public static int[] dfs(int[][] land, int row, int col) {

        int mr = row;
        int mc = col;

        for (int i = row; i < land.length; i++) {
            if (land[i][col] != 1) {
                break;
            }
            mr = i;
        }

        for (int j = col; j < land[0].length; j++) {
            if (land[row][j] != 1) {
                break;
            }
            mc = j;
        }

        for (int i = row; i <= mr; i++) {
            for (int j = col; j <= mc; j++) {
                land[i][j] = 0;
            }
        }

        return new int[]{row, col, mr, mc};
    }

    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (land[i][j] == 1) {
                    int[] temp = dfs(land, i, j);
                    ans.add(temp);
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}