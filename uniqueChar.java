/*
 * DATE: 01/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/first-unique-character-in-a-string/submissions/2189795312/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:first unique character in a string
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

class uniqueChar {
    public int firstUniqChar(String s) {
        int [] r=new int[26];
        for(int i=0;i<s.length();i++){
            r[s.charAt(i)-'a']++;
        }
        for( int i=0;i<s.length();i++){
            if(r[s.charAt(i)-'a']==1){
                return i;
            }
        }
        return -1;
    }
}