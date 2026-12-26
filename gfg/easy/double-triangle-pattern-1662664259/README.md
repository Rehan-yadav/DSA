# Number Bridge Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, print a number bridge pattern where the **ith** row contains numbers from 1 to i in increasing order followed by numbers from i to 1 in decreasing order, properly spaced as shown in the output.

 **Examples:** 

```
Input: n = 5
Output:
1 1
12 21
123 321
1234 4321
1234554321
``` ```
Input: n = 4
Output:
1 1
12 21
123 321
12344321
```

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T20:36:57.830Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int sp=2*n-2;
        for(int i=1; i<=n ; i++){
            for(int j=1; j<=i ; j++){
                System.out.print(j);
            }
            //sp
            for(int j=1 ; j<=sp ; j++){
                System.out.print(" ");
            }
            for(int j=i ; j>=1 ; j--){
                System.out.print(j);
            }
            System.out.println();
            sp-=2;
        }
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/double-triangle-pattern-1662664259/1)