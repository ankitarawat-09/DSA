/*
 * DATE:22/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/check-if-the-sentence-is-pangram/submissions/2204954238/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:check if the sentence is a pangram, a pangram is a sentence that contains every single letter of the alphabet at least once.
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
    public boolean checkIfPangram(String sentence) {
        int l=sentence.length();
        if(l<26){
                return false;
        }
         boolean[] alpha=new boolean[26]; // here it carries letters from 0 to 25
         int count = 0;
         for(int i=0;i<l;i++){
           int index= sentence.charAt(i)-'a'; // ye 0 se 25 tk alphbets ka index decide krega acc to ASCII value of indexes
           if(!alpha[index]){
            alpha[index]=true;
            count++;
           }
           if(count==26){
            return true;
           }
         }
         return false;
    }
}