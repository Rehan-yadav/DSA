# Right-Angled Number Triangle Pattern

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a number  **n**. The task is to print Right-Angled Number Triangle with n lines.

 **Note:** There is a space between two adjacent number in the pattern.

 **Examples:** 

```
Input: n = 4
Output:
1
1 2  
1 2 3
1 2 3 4
Explanation: For n = 4 there are 4 rows in the output and the number of elements increases with an increase in the row.
``` ```
Input: n = 5 
Output:
1
1 2 
1 2 3
1 2 3 4
1 2 3 4 5
Explanation: For n = 5 there are 5 rows in the output and the number of elements increases with an increase in the row.
```

 **Constraints:** 1 ≤ n ≤ 20

## Solution

**Language:** Java  
**Runtime:** 0.1 s  
**Memory:** N/A  
**Submitted:** 2026-12-25T19:47:03.759Z  

```java
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for(int i=1 ; i<=n; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print(j+" ");
            }
            System.out.println();
            }

        sc.close();
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/right-angled-number-triangle/1)