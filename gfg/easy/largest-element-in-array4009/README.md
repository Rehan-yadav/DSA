# Largest in Array

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array **arr[].** The task is to find the largest element and return it.

 **Examples:** 

```
Input: arr[] = [1, 8, 7, 56, 90]
Output: 90
Explanation: The largest element of the given array is 90.
``` ```
Input: arr[] = [5, 5, 5, 5]
Output: 5
Explanation: The largest element of the given array is 5.
``` ```
Input: arr[] = [10]
Output: 10
Explanation: There is only one element which is the largest.
```

## Solution

**Language:** Java  
**Runtime:** 0.62 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T11:44:31.825Z  

```java
class Solution {
    public static int largest(int[] arr) {
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        for(int i=0 ; i<n ; i++){
            max=Math.max(max,arr[i]);
        }
        return max;
        
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/largest-element-in-array4009/1)