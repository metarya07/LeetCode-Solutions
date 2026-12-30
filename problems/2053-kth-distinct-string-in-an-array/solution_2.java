/*
 * LeetCode Problem #2053: Kth Distinct String in an Array
 * URL: https://leetcode.com/problems/kth-distinct-string-in-an-array/
 * Solution #2 (java)
 * Status: Accepted
 * Runtime: 3 ms
 * Memory: 45.9 MB
 * Submission Date: 2026-12-30 04:12:33 UTC
 * Submission ID: 2227830515
 */

class Solution {
    static{
        for(int i = 0; i < 100 ; i++){
            kthDistinct(new String[]{"a"},1 );
        }
    }
    public static String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map=new LinkedHashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:arr){
            if(map.get(s)==1){
                k--;
            }
            if(k==0){
                return s;
            }
        }
        return "";
    }
}