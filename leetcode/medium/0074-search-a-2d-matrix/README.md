# Search a 2D Matrix

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an `m x n` integer matrix `matrix` with the following two properties:

- Each row is sorted in non-decreasing order.
- The first integer of each row is greater than the last integer of the previous row.

Given an integer `target`, return `true` *if* `target` *is in* `matrix` *or* `false` *otherwise*.

You must write a solution in `O(log(m * n))` time complexity.

 

Original
Java
 **Example 1:** 

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
Output: true

```

 **Example 2:** 

```
Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
Output: false

```

 

 **Constraints:** 

- `m == matrix.length`
- `n == matrix[i].length`
- `1 <= m, n <= 100`
- `-104 <= matrix[i][j], target <= 104`

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 43.6 MB (beats 20.41%)  
**Submitted:** 2027-01-01T18:30:38.871Z  

```java
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;
        int low1=0;
        int high1=m-1;
        while(low1<=high1){
            int mid1=low1+(high1-low1)/2;
            if(matrix[mid1][n-1]==target) return true;
            else if(matrix[mid1][n-1]<target){
                low1=mid1+1;
            }
            else{
                int low=0;
                int high=n-1;
                while(low<=high){
                    int mid=low+(high-low)/2;
                    if(matrix[mid1][mid]==target) return true;
                    else if(matrix[mid1][mid]<target){
                        low=mid+1;
                    }
                    else{
                        high=mid-1;
                    }
                }
                high1=mid1-1;
            }
        }
    
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/search-a-2d-matrix/)