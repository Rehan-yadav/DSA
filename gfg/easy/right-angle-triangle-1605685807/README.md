# Solid Right Angle Triangle Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n** **.** Write a program to print the Right angle triangle wall **.** The length of perpendicular and base is **s.** 

 **Note:** Print exactly single " " after " *". Print a new line after printing the triangle.

 **Examples:** 

```
Input: n = 4
Output:
* 
 **  
 ** * 
 ** **  
Explanation: Length of perpendicular and base of triangle is 4.
``` ```
Input: n = 3
Output:
* 
 **  
 ** * 
Explanation: Length of perpendicular and base of triangle is 3.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T19:45:07.434Z  

```java
class Solution {
    public void printPattern(int n) {
        for(int i=1 ; i<=n ; i++){
            for(int j=1; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/right-angle-triangle-1605685807/1)