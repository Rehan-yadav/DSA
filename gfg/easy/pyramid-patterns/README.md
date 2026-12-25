# Pyramid Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, print a pyramid pattern of stars with n rows. Each row consists of leading spaces followed by asterisks such that the stars are centered, with the first row having 1 star and each subsequent row having 2 more stars than the previous row.

 **Examples:** 

```
Input: n = 4 
Output:
   *
  ***
   *
  ***
Explanation: The pyramid has 4 rows. Row 1 has 3 leading spaces and 1 star, row 2 has 2 leading spaces and 3 stars, row 3 has 1 leading space and 5 stars, and row 4 has 0 leading spaces and 7 stars.
``` ```
Input: n = 5 
Output:
    *
   ***
    *
   ***
    *
Explanation: The pyramid has 1 row with 0 leading spaces and 1 star.
```

## Solution

**Language:** Java  
**Runtime:** 0.05 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T20:01:12.861Z  

```java
class Solution {
    public void printPyramid(int n) {
        for(int i=1 ; i<=n ; i++){
            //sp
            for(int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }
            for(int j=1 ; j<=2*i-1 ; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pyramid-patterns/1)