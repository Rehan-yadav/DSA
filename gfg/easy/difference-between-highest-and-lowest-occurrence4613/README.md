# Highest and Lowest Frequencies

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array, the task is to find the difference between the highest occurrence and lowest occurrence of any numbers in an array. If only one type of element is present in the array return 0

 **Examples:** 

```
Input: arr[] = [1, 2, 2]
Output: 1
Explanation: Lowest occurring element (1) occurs once. Highest occurring element (2) occurs 2 times
``` ```
Input: arr[] = [7, 8, 4, 5, 4, 1, 1, 7, 7, 2, 5]
Output: 2
Explanation : Lowest occurring element (2) occurs once. Highest occurring element (7) occurs 3 times
```

## Solution

**Language:** Java  
**Runtime:** 0.27 s  
**Memory:** N/A  
**Submitted:** 2026-12-28T19:23:11.689Z  

```java
class Solution {
    public int findDiff(int[] arr) {
        int n=arr.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0 ; i<n; i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int maxv=0;
        int minv=0;
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            if(entry.getValue()>max){
                max=entry.getValue();
                maxv=entry.getKey();
            }
            
            if(entry.getValue()<min){
                min=entry.getValue();
                minv=entry.getKey();
            }
        }
        if(maxv!=minv){
            return max-min;
        }
        else return 0;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/difference-between-highest-and-lowest-occurrence4613/1)