/*
 * DATE: 30/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/three-consecutive-odds/submissions/2206429476/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:three consecutive odds
 * __________________________________________________
 * 
 * __________________________________________________
 *
 * INSIGHTS GAINED FROM THIS QUESTION:
 * (NOTES, IDEAS, NEW TRICKS FOR QUICK REVISION)
 * __________________________________________________
 * 
 * __________________________________________________
 *
 */
class Solution {
    public boolean threeConsecutiveOdds(int[] arr) {
        int count = 0;

        for (int num : arr) {
            if (num % 2 != 0) {
                count++;
                if (count == 3) {
                    return true;
                }
            } else {
                count = 0;
            }
        }

        return false;
    }
}