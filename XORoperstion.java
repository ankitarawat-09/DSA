/*
 * DATE: 01/12/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/xor-operation-in-an-array/submissions/2207359567/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:XOR operation in an array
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
    public int xorOperation(int n, int start) {
        int result=0;
        for(int i=0;i<n;i++){
            result^=(start+2*i);
        }
            return result;
        
    }
}