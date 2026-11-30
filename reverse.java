/*
 * DATE: 31/10/2026
 *
 * PROBLEM LINK: https://takeuforward.org/practice/dsa/reverse-a-number
 * PROBLEM STATEMENT:reverse a number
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


class reverse {
    public int reverseNumber(int n) {
     int reverse=0;
      while(n>0){
        int digit=n%10;
        reverse=reverse*10+digit;
        n=n/10;
      }
      return reverse;
    }
}