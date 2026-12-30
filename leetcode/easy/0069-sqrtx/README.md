# Sqrt(x)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a non-negative integer `x`, return *the square root of* `x` *rounded down to the nearest integer*. The returned integer should be **non-negative** as well.

You **must not use** any built-in exponent function or operator.

- For example, do not use `pow(x, 0.5)` in c++ or `x ** 0.5` in python.

 

Original
Java
 **Example 1:** 

```
Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.

```

 **Example 2:** 

```
Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.

```

 

 **Constraints:** 

- `0 <= x <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 98.46%)  
**Memory:** 42.8 MB (beats 12.30%)  
**Submitted:** 2026-12-30T15:14:46.619Z  

```java
class Solution {
    public int mySqrt(int x) {
        long low=1,high=x;
        long ans=0;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(mid*mid==(long)x) return (int)mid;
            else if(mid*mid>x){
                high=mid-1;
            }
            else{
                ans=mid;
                low=mid+1;
            }
        }
        return (int)ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/sqrtx/)