/*
 * DATE:25/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/submissions/2206414564/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:divisible and Non-divisible Sums Difference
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
    public int differenceOfSums(int n, int m) {
        int num1 = 0;
        int num2 = 0;

        for (int i = 1; i <= n; i++) {
            if (i % m == 0) {
                num2 += i;      // Divisible by m
            } else {
                num1 += i;     // Not divisible by m
            }
        }

        return num1 - num2;
    }
}