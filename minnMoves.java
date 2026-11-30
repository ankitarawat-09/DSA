/*
 * DATE: 30/10/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/minimum-moves-to-equal-array-elements-iii/submissions/2188805632/?envType=daily-question&envId=2026-11-03
 * PROBLEM STATEMENT: minimum moves to equal array elements 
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
class minnMoves {
    public int minMoves(int[] nums) {
        int max=nums[0];
        for(int num:nums){
            if(num>max){
                max=num;
            }
        }
        int moves=0;
        for(int num:nums){
            moves+=max-num;
        }
            return moves;
    }

}