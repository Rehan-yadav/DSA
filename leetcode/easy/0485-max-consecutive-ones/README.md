# Max Consecutive Ones

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a binary array `nums`, return *the maximum number of consecutive* `1` *'s in the array*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,1,0,1,1,1]
Output: 3
Explanation: The first two digits or the last three digits are consecutive 1s. The maximum number of consecutive 1s is 3.

```

 **Example 2:** 

```
Input: nums = [1,0,1,1,0,1]
Output: 2

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `nums[i]` is either `0` or `1`.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.47%)  
**Memory:** 52.2 MB (beats 27.12%)  
**Submitted:** 2026-12-27T11:50:35.633Z  

```java
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n=nums.length;
        int max=0;
        int cnt=0;
        for(int i=0 ; i<n ; i++){
            if(nums[i]==1){
                cnt++;
                if(cnt>max){
                    max=cnt;
                }
            }
            else{
                if(cnt>max){
                    max=cnt;
                }
                cnt=0;
            }
        }
        if(cnt>max){
            max=cnt;
        }
        return max;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/max-consecutive-ones/)