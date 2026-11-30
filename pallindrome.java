/*
 * DATE:15/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/palindrome-number/submissions/2197365669/
 * PROBLEM STATEMENT: pallindrome number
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
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        String s = String.valueOf(x);
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}