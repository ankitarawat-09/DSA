/*
 * DATE: 06/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/key-pair5616/1
 * PROBLEM STATEMENT:two sum problem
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

class twoSum {
    boolean twoSum(int arr[], int target) {
        // code here
        HashSet<Integer> seen = new HashSet<>();

              for (int num : arr) {
                  int complement = target - num;
                    if (seen.contains(complement)) {
                      return true;
                  }
                  seen.add(num);
              }

              return false;
    }
}