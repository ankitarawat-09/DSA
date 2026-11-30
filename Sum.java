/*
 * DATE: 12/11/2026
 *
 * PROBLEM LINK: https://leetcode.com/problems/two-sum/submissions/2197342956/
 * PROBLEM STATEMENT:twoSum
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

class Sum{
    public int[] twoSum(int[] num,int target){
        int [] emptyArray=new int[2]; 
        for(int i=0;i<num.length;i++){
            for(int j=i+1;j<num.length;j++){
                if(num[i]+num[j]==target){
                    emptyArray[0]=i;
                    emptyArray[1]=j;
                    return emptyArray;
                    
                }
            }
        }
        return emptyArray;
    }
        
        
    }