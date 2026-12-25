# Inverted Triangle of Stars

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, print an inverted isosceles triangle of stars such that the height of the triangle is **n**.

 **Examples:** 

```
Input: n = 4
Output: 
  ***
   *
  ***
   *
``` ```
Input: n = 3
Output:
  *
 ***
  *
```

## Solution

**Language:** Java  
**Runtime:** 0.11 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T20:05:25.358Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int st=2*n-1;
        for(int i=1 ; i<=n ; i++){
            //sp
            for(int j=1 ; j<=i-1 ; j++){
                System.out.print(" ");
            }
            for(int j=1; j<=st ; j++){
                System.out.print("*");
            }
            st-=2;
            System.out.println();
        }
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/inverted-triangle-of-stars0110/1)