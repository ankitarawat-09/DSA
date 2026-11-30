/*
 * DATE: 29/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/find-words-containing-character/submissions/2206428995/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT: words containing characters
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
    public List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> result = new ArrayList<>();
         for (int i = 0; i < words.length; i++) {
            if (words[i].indexOf(x) != -1) {
                result.add(i);
            }
        }
        
        return result;
    }
}