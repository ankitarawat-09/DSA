/*
 * DATE: 29/10/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/add-digits/submissions/2188791186/?envType=problem-list-v2&envId=prshgx6i
 * PROBLEM STATEMENT:add digits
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



class addDigit{
    public int addDigits(int num) {
        if(num<10){
            return num;
        }
     int sum=0;
        while(num>0){

            sum+=num%10;
           num/=10;
        }
     return addDigits(sum);
    }

}