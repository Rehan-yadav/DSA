# Half Diamond Star Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, print the Half Diamond Star Pattern using * characters as shown in the examples.

 **Examples:** 

```
Input: 5
Output:
* 
 **  
 ** * 
 ** **  
 ** ** *
 ** ** 
 ** *
 ** 
*
``` ```
Input: 3
Output:
* 
 **  
 ** * 
 ** 
*
```

## Solution

**Language:** Java  
**Runtime:** 1.03 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T20:20:41.859Z  

```java
class Solution {
    public void printHalfStar(int n) {
        int st=n-1;
        for(int i=1 ; i<=2*n-1 ; i++){
            if(i<=n){
                for(int j=1 ; j<=i ; j++){
                    System.out.print("* ");
                }
            }
            else{
                for(int j=1; j<=st ; j++){
                    System.out.print("* ");
                }
                st--;
            }
            System.out.println();
        }
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/triangle-pattern-1661718013/1)