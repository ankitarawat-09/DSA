/*
 * DATE: 04/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/largest-element-in-array4009/1
 * PROBLEM STATEMENT:largest in Array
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

class largestArr{
    public static int largest(int[] arr) {
        // code here
        int max = arr[0];

                for (int i = 1; i < arr.length; i++) {
                    if (arr[i] > max) {
                        max = arr[i];
                    }
                }

                return max;
    }
}
