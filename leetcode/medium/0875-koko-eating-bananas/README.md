# Koko Eating Bananas

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Koko loves to eat bananas. There are `n` piles of bananas, the `ith` pile has `piles[i]` bananas. The guards have gone and will come back in `h` hours.

Koko can decide her bananas-per-hour eating speed of `k`. Each hour, she chooses some pile of bananas and eats `k` bananas from that pile. If the pile has less than `k` bananas, she eats all of them instead and will not eat any more bananas during this hour.

Koko likes to eat slowly but still wants to finish eating all the bananas before the guards return.

Return the **minimum** integer `k` such that she can eat all the bananas **within** `h` hours.

 

Original
Java
 **Example 1:** 

 **Input:** piles = [3,6,7,11], h = 8

 **Output:** 4

 **Explanation:** 

At a speed of 4 bananas per hour, Koko takes 1, 2, 2, and 3 hours to finish the respective piles, totaling 8 hours.

 **Example 2:** 

 **Input:** piles = [30,11,23,4,20], h = 5

 **Output:** 30

 **Explanation:** 

Koko must finish each pile in exactly 1 hour, so her minimum eating speed must be 30 bananas per hour.

 **Example 3:** 

 **Input:** piles = [30,11,23,4,20], h = 6

 **Output:** 23

 **Explanation:** 

At a speed of 23 bananas per hour, Koko takes 2 hours for the first pile and 1 hour for each remaining pile, totaling 6 hours.

 

 **Constraints:** 

- `1 <= piles.length <= 104`
- `piles.length <= h <= 109`
- `1 <= piles[i] <= 109`

## Solution

**Language:** Java  
**Runtime:** 25 ms (beats 17.59%)  
**Memory:** 47.5 MB (beats 15.57%)  
**Submitted:** 2026-12-31T07:06:18.794Z  

```java
class Solution {
    static boolean check(int[] arr,long mid,int h){
        long cnt=0;
        for(int i=0; i<arr.length ; i++){
            cnt+=Math.ceil((double)arr[i]/mid);
        }
        if(cnt<=h) return true;
        else return false;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long low=1;
        long max=0;
        for(int i=0;i<piles.length ; i++){
            if(max<piles[i]){
                max=piles[i];
            }
        }
        long high=max;
        long ans=0;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(check(piles,mid,h)){
                ans=mid;
                high=mid-1;
            }    
            else{
                low=mid+1;
            }
        }
        return (int)ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/koko-eating-bananas/)