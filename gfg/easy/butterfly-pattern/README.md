# Butterfly Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**, print Butterfly pattern using **'*'** character **.** The pattern contains **2n - 1 rows**, with the upper half expanding from 1 to n stars on each side and the lower half contracting from n - 1 to 1 star on each side, with spaces separating the two halves.

 **Examples:** 

```
Input: n = 4
Output:
 **  
   
 * * 
  *** 
 * * 
   
 **  
Explanation: The pattern contains 7 rows, expanding from 1 to 4 stars on each side and then contracting symmetrically.
``` ```
Input: n = 5 
Output: 
 **  
   
 * * 
      
    * 
      
 * * 
   
 ** 
Explanation: The pattern contains 9 rows, expanding from 1 to 5 stars on each side and then contracting symmetrically.
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T08:03:45.044Z  

```java
class Solution {
    public void printButterflyPattern(int n) {
        int sp1=2*(n-1)-1;
        for(int i=1 ; i<n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int j=sp1 ; j>=1; j--){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            sp1-=2;
            System.out.println();
        }
        for(int i=1 ; i<=2*n-1; i++){
            System.out.print("*");
        }
        System.out.println();
        
        int sp2=1;
        for(int i=n-1 ; i>0 ; i--){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            for(int j=sp2 ; j>=1; j--){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            sp2+=2;
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/butterfly-pattern/1)