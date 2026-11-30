/*
 * DATE: 11/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/count-the-digits-that-divide-a-number/submissions/2197333503/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT: count the digits that divide a number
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
class countDigits {
    public int countDigits(int num) {
        int n=0;
        int temp=num;
        while(temp>0){
            int digit=temp%10;
            if(digit!=0&& num%digit==0){
                n++;
            }
              temp/=10;
        }
        return n;
    }
}