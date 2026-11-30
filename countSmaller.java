/*
 * DATE: 03/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/count-of-smaller-elements5947/1
 * PROBLEM STATEMENT:count of smaller elements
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
class countSmaller {
    public int countOfElements(int x,List<Integer>arr) {
        // code here
        int count = 0;
                for (int num : arr) {
                    if (num <= x) {
                        count++;
                    }
                }
                return count;
        
    }
}