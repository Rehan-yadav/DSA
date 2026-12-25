# Diamond Shape Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number **n**, print a diamond-shaped star pattern consisting of 2n rows, where the number of stars increases from 1 to n and then decreases from n to 1, forming a diamond.

 **Examples:** 

```
Input: n = 5
Output:

``` ```
Input: n = 3
Output:

```

## Solution

**Language:** Java  
**Runtime:** 0.87 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T20:13:37.851Z  

```java
class Solution {
    public void printDiamond(int n) {
        for(int i=1 ; i<=n  ; i++){
            //sp
            for(int j=n-1; j>=i; j--){
                System.out.print(" ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
        for(int i=1 ; i<=n  ; i++){
            //sp
            for(int j=1; j<=i-1; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=n-i+1 ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pattern/1)