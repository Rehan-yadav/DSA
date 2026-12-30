# Rotation Count

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an increasing sorted array **arr[]** containing distinct integers, the array has been rotated **k** times to the right. Find the value of k.

 **Examples:** 

```
Input: arr[] = [5, 1, 2, 3, 4]
Output: 1
Explanation: The given array is [5, 1, 2, 3, 4]. The original sorted array is [1, 2, 3, 4, 5]. We can see that the array was rotated 1 time to the right.

``` ```
Input: arr[] = [1, 2, 3, 4, 5]
Output: 0
Explanation: The given array is not rotated.
``` ```
Input: arr[] = [6, 9, 2, 4]
Output: 2
Explanation: The original array is [2, 4, 6, 9] and we get the above array after two rotations.
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-30T19:21:02.143Z  

```java
class Solution {
    public int findKRotation(int arr[]) {
        int low=0,high=arr.length-1;
        int min=Integer.MAX_VALUE;
        int mini=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[low]<=arr[mid]){
                if(min>arr[low]){
                    min=arr[low];
                    mini=low;
                }
                low=mid+1;
            }
            else{
                if(min>arr[mid]){
                    min=arr[mid];
                    mini=mid;
                }
                high=mid-1;
            }
        }
        return mini;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/rotation4723/1)