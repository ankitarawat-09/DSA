/*
 * DATE: 05/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/palindromic-array-1587115620/1
 * PROBLEM STATEMENT:array in palindrome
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
class ArrayPalindrome {
    public static boolean isPalinArray(int[] arr) {
        // Iterate through each number in the array
        for (int num : arr) {
            if (!isPalindrome(num)) {
                return false; 
            }
        }
        return true; 
    }
    private static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;

        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }

        return original == reversed;
    }
}
