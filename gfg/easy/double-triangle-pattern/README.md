# Mirrored Bridge Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, print the mirrored bridge pattern using ' *' characters as shown in the examples.

 **Examples:** 

```
Input: 5
Output:
    **
      
 * *
  
 ** 
 ** 
  
 * *
      
    **

``` ```
Input: 3
Output:
  **
  
 ** 
 ** 
  
  **
```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T07:23:57.165Z  

```java
class Solution {
    public void printMirroredBridge(int n) {
        int sp1=0;
        for(int i=n ; i>=1 ; i--){
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            for(int j=0 ; j<sp1 ; j++){
                System.out.print(" ");
            }
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            sp1+=2;
            System.out.println();
        }
        
        
        int sp2=2*n-2;
        for(int i=1 ; i<=n ; i++){
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            for(int j=0 ; j<sp2 ; j++){
                System.out.print(" ");
            }
            for(int j=i ; j>=1 ; j--){
                System.out.print("*");
            }
            sp2-=2;
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/double-triangle-pattern/1)