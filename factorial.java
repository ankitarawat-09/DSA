/*
 * DATE: 10/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/factorial5739/1
 * PROBLEM STATEMENT:factorial of a number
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
class factorial {
    int factorial(int n) {
        int res = 1;
        for (int i = 1; i <= n; i++) {
            res *= i;
        }
        return res;
    }
}
