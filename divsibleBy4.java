/*
 * DATE:20/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/check-if-divisible-by-43813/1
 * PROBLEM STATEMENT: check if a number is divisible by 4 or not.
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
    boolean divisibleBy4(String s) {
        // code here
        int n=s.length();
        if(n==1){
            return (s.charAt(0) - '0') % 4 == 0;

        }
        int lastDigit = s.charAt(n - 1) - '0';
               int secondLastDigit = s.charAt(n - 2) - '0';
               int lastTwoDigits = secondLastDigit * 10 + lastDigit;

               return lastTwoDigits % 4 == 0;
    }
}