/*
 * DATE:27/10/2026
 *
 * PROBLEM LINK:https://takeuforward.org/practice/dsa/pattern-2 
 * PROBLEM STATEMENT:star pattern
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

class starPattern {
    public void pattern2(int n) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
            System.out.print("*");
        }
        System.out.println();
        }
    }
}