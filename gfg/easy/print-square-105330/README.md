# Print Hollow Square

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer  **n**, print the hollow square pattern of size **n**  using **'*'** character **.** 

 **Examples:** 

```
Input: n = 4
Output:
 ** ** 
 ** 
 ** 
 ** ** 
Explanation: It's a hollow square! Each side contains n = 4.

``` ```
Input: n = 3
Output:
 ** * 
 ** 
 ** *
Explanation: It's a hollow square! Each side contains n = 3.
```

## Solution

**Language:** Java  
**Runtime:** 0.09 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T07:36:48.426Z  

```java
class Solution {
    public void printHollowSquare(int n) {
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<n ; j++){
                if(i==0 || i==n-1 || j==0 || j==n-1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-square--105330/1)