/*
 * DATE:21/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/add-digits/submissions/2204928391/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:add digits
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
    public int addDigits(int num) {
        while(num>=10){
            int sum=0;
            while(num>0){
                sum+=num%10; // takes the last digit of the number
                num/=10;   //removes the last digit
            }
            num=sum;
        }
        return num;
    
    }
}