# Intersection of Two Arrays

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two integer arrays `nums1` and `nums2`, return *an array of their intersection*. Each element in the result must be **unique** and you may return the result in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2]

```

 **Example 2:** 

```
Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [9,4]
Explanation: [4,9] is also accepted.

```

 

 **Constraints:** 

- `1 <= nums1.length, nums2.length <= 1000`
- `0 <= nums1[i], nums2[i] <= 1000`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 98.04%)  
**Memory:** 44.3 MB (beats 68.40%)  
**Submitted:** 2026-12-29T18:41:31.365Z  

```java
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set=new HashSet<>();
        for(int i=0 ; i<nums1.length ; i++){
            set.add(nums1[i]);
        }
        ArrayList<Integer> check=new ArrayList<>();
        for(int i=0 ; i<nums2.length ; i++){
            if(set.contains(nums2[i])){
                check.add(nums2[i]);
                set.remove(nums2[i]);
            }
        }
        int[] ans=new int[check.size()];
        for(int i=0 ; i<ans.length ; i++){
            ans[i]=check.get(i);
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/intersection-of-two-arrays/)