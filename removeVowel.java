/*
 * DATE: 18/11/2026
 *
 * PROBLEM LINK: https://www.geeksforgeeks.org/problems/remove-vowels-from-string1446/1
 * PROBLEM STATEMENT: remove all vowels from a given string.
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
    public String removeVowels(String s) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u') {
                result.append(ch);
            }
        }

        return result.toString();
    }
}
