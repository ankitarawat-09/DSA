/*
 * DATE:26/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/sign-of-the-product-of-an-array/submissions/2206416330/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:sign of the product of an array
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
    public int arraySign(int[] nums) {
        int negativeCount = 0;
        
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                return 0;
            } else if (nums[i] < 0) {
                negativeCount++;
            }
        }
        
        if (negativeCount % 2 == 0) {
            return 1;
        } else {
            return -1;
        }
    }
}