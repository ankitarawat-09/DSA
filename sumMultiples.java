/*
 * DATE: 02/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/sum-multiples/submissions/2189810003/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT: sum multiples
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

class sumMultiples {
    public int sumOfMultiples(int n) {
        int sum=0;
        for(int i=1;i<=n;i++){
                if(i%3==0 || i%5==0 || i%7==0){
                    sum += i;
                }
        }
    return sum;
    }

}