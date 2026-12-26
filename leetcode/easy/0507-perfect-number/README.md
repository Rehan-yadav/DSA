# Perfect Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A **perfect number** is a **positive integer** that is equal to the sum of its **positive divisors**, excluding the number itself. A **divisor** of an integer `x` is an integer that can divide `x` evenly.

Given an integer `n`, return `true` *if* `n` *is a perfect number, otherwise return* `false`.

 

Original
Java
 **Example 1:** 

```
Input: num = 28
Output: true
Explanation: 28 = 1 + 2 + 4 + 7 + 14
1, 2, 4, 7, and 14 are all divisors of 28.

```

 **Example 2:** 

```
Input: num = 7
Output: false

```

 

 **Constraints:** 

- `1 <= num <= 108`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 96.52%)  
**Memory:** 41.3 MB (beats 92.33%)  
**Submitted:** 2026-12-26T20:15:34.024Z  

```java
class Solution {
    public boolean checkPerfectNumber(int num) {
        int sum=0;
        for(int i=1; i*i<num ; i++){
            if(num%i==0){
                sum+=i;
                int div=num/i;
                if(div!=i && div!=num){
                    sum+=div;
                }
            }
        }
        return num==sum;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/perfect-number/)