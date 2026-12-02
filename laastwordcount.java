/*
 * DATE: 02/12/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/length-of-last-word/
 * PROBLEM STATEMENT: length of last word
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

class lastwordcount {
    public int lengthOfLastWord(String s) {
        int length =0;
        int i=s.length()-1;
        while(i>=0&&s.charAt(i)==' '){
            i--;
        }
        while(i>=0&&s.charAt(i)!=' '){
            length++;
            i--;
        }
        return length;
            }
}