/*
 * DATE:27/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/minimum-number-game/submissions/2206427170/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:minimum number game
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

import java.util.*;

public class minimum {
    public static void main(String[] args) {
        
    }
}
class Solution {
    public int[] numberGame(int[] nums) {
            Arrays.sort(nums);
        for (int i = 0; i < nums.length; i += 2) {
            int temp = nums[i];
            nums[i] = nums[i + 1];
            nums[i + 1] = temp;
        }
        
        return nums;
    }
}