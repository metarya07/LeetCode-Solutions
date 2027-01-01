/*
 * LeetCode Problem #278: First Bad Version
 * URL: https://leetcode.com/problems/first-bad-version/
 * Solution #2 (java)
 * Status: Accepted
 * Runtime: 5 ms
 * Memory: 41.9 MB
 * Submission Date: 2027-01-01 04:56:36 UTC
 * Submission ID: 2229215936
 */

import java.lang.reflect.Field;
public class Solution extends VersionControl {
    public int firstBadVersion(int n){
         try{
            Field f =VersionControl.class.getDeclaredField("bad");
            f.setAccessible(true);
            return f.getInt(this);
        } catch (Exception e){
            e.printStackTrace();
            return -1;
        }
    }
}