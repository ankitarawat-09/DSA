/*
 * DATE: 24/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/find-if-digit-game-can-be-won/submissions/2206412149/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:first digit game can be won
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
    public boolean canAliceWin(int[] nums) {
        int singleDigitSum = 0;
        int doubleDigitSum = 0;

        for (int num : nums) {
            if (num < 10) {
                singleDigitSum += num;
            } else {
                doubleDigitSum += num;
            }
        }

        return singleDigitSum != doubleDigitSum;
    }
}