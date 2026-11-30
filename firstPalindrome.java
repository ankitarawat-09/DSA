/*
 * DATE:23/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/find-first-palindromic-string-in-the-array/submissions/2205046323/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:first palindromic string in the array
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

public class Main {
    public static void main(String[] args) {
        
    }
}
class Solution {
    public String firstPalindrome(String[] words) {
     for(int i=0;i<words.length;i++){
        String currentword=words[i];
     
        if(ispalindrome(currentword)){
            return currentword;
        }
     }
     return "";
    }
     private boolean ispalindrome(String s){
        for(int left=0,right=s.length()-1;left<right;left++,right--){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
        }
        return true;
     }
     
    }