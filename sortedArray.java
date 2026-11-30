/*
 * DATE:07/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/check-if-an-array-is-sorted0701/1
 * PROBLEM STATEMENT:check sorted array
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
class sortedArray {
    public boolean isSorted(int[] arr) {
        // code here
        for(int i=1;i<arr.length;i++){
            if(arr[i]<arr[i-1]){
                return false;
            }
        }
        return true;
    }
}