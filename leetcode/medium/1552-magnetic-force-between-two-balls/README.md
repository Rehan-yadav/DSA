# Magnetic Force Between Two Balls

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

In the universe Earth C-137, Rick discovered a special form of magnetic force between two balls if they are put in his new invented basket. Rick has `n` empty baskets, the `ith` basket is at `position[i]`, Morty has `m` balls and needs to distribute the balls into the baskets such that the **minimum magnetic force** between any two balls is **maximum**.

Rick stated that magnetic force between two different balls at positions `x` and `y` is `|x - y|`.

Given the integer array `position` and the integer `m`. Return *the required force*.

 

Original
Java
 **Example 1:** 

```
Input: position = [1,2,3,4,7], m = 3
Output: 3
Explanation: Distributing the 3 balls into baskets 1, 4 and 7 will make the magnetic force between ball pairs [3, 3, 6]. The minimum magnetic force is 3. We cannot achieve a larger minimum magnetic force than 3.

```

 **Example 2:** 

```
Input: position = [5,4,3,2,1,1000000000], m = 2
Output: 999999999
Explanation: We can use baskets 1 and 1000000000.

```

 

 **Constraints:** 

- `n == position.length`
- `2 <= n <= 105`
- `1 <= position[i] <= 109`
- All integers in `position` are **distinct**.
- `2 <= m <= position.length`

## Solution

**Language:** Java  
**Runtime:** 44 ms (beats 91.83%)  
**Memory:** 78.5 MB (beats 60.42%)  
**Submitted:** 2027-01-01T13:22:16.743Z  

```java
class Solution {
    static boolean check(int[] arr,int mid,int m){
        int cnt=1;
        int last=arr[0];
        for(int i=1 ; i<arr.length ; i++){
            if(arr[i]-last>=mid){
                cnt++;
                last=arr[i];
            }
        }
        if(cnt>=m) return true;
        else return false;
    }
    public int maxDistance(int[] position, int m) {
        int n=position.length;
        Arrays.sort(position);
        int low=1;
        int high=position[n-1]-position[0];
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(position,mid,m)){
                ans=mid;
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return ans;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/magnetic-force-between-two-balls/)