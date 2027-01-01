# Aggressive Cows

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array **arr[]**, which denotes the positions of stalls. All the positions are distinct. There are **k** aggressive cows.

Assign the cows to the stalls such that the **minimum** distance between any two cows is **maximized.** 

 **Examples:** 

```
Input: arr[] = [1, 2, 4, 8, 9], k = 3
Output: 3
Explanation: The first cow can be placed at arr[0], the second at arr[2], and the third at arr[3]. The minimum distance between any two cows is 3 (between arr[0] and arr[2]), which is the maximum possible among all valid arrangements.
``` ```
Input: arr[] = [10, 1, 2, 7, 5], k = 3
Output: 4
Explanation: The first cow can be placed at arr[0], the second at arr[1], and the third at arr[4]. In this arrangement, the minimum distance between any two cows is 4 (between arr[1] and arr[4]), which is the maximum possible among all valid arrangements.
```

## Solution

**Language:** Java  
**Runtime:** 0.33 s  
**Memory:** N/A  
**Submitted:** 2027-01-01T13:16:38.182Z  

```java
class Solution {
    static boolean check(int[] arr,int mid,int k){
        int cnt=1;
        int last=arr[0];
        for(int i=0; i<arr.length ; i++){
            if((arr[i]-last)>=mid){
                cnt++;
                last=arr[i];
            }
            
        }
        if(cnt>=k) return true;
        else return false;
    }
    public int aggressiveCows(int[] arr, int k) {
        int low=1;
        Arrays.sort(arr);
        int high=arr[arr.length-1]-arr[0];
        int ans=0;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(check(arr,mid,k)){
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

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/aggressive-cows/1)