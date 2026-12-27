# All Divisors of Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n,** return all the divisors of n in the ascending order.    **Examples:** 

```
Input: n = 20
Output: 1 2 4 5 10 20
Explanation: 20 is completely divisible by 1, 2, 4, 5, 10 and 20.

``` ```
Input: n = 21191
Output: 1 21191
Explanation: As 21191 is a prime number, it has only 2 factors(1 and the number itself).
```

## Solution

**Language:** Java  
**Runtime:** 0.22 s  
**Memory:** N/A  
**Submitted:** 2026-12-27T11:38:12.027Z  

```java
class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        ArrayList<Integer> ans=new ArrayList<>();
        
        for(int i=1 ; i*i<=n ; i++){
            if(n%i==0){
                ans.add(i);
                int t=n/i;
                if(ans.get(ans.size()-1)!=t){
                    ans.add(t);
                }
            }
        }
        Collections.sort(ans);
        return ans;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/all-divisors-of-a-number/1)