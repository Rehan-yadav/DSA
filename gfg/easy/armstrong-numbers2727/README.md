# Armstrong Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer **n**, determine whether it is an Armstrong number or not.

An Armstrong number is a number where, sum of each digit raised to the power digit count, is equal to the original number.

 **Examples:** 

```
Input: n = 153
Output: true
Explanation: 13 + 53 + 33 = 153, which is equal to the original number.

``` ```
Input: n = 1634
Output: true
Explanation: 14 + 64 + 34 + 44 = 1634, which is equal to the original number.

``` ```
Input: n = 100
Output: false
Explanation: 13 + 03 + 03 = 1, which is not equal to 100.
```

## Solution

**Language:** Java  
**Runtime:** 0.04 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T20:09:16.906Z  

```java
class Solution {
    public boolean armstrongNumber(int n) {
        int arm=0;
        int num=n;
        int cnt=0;
        while(num!=0){
            cnt++;
            num/=10;
        }
        num=n;
        while(num!=0){
            int rem=num%10;
            arm+=Math.pow(rem,cnt);
            num/=10;
        }
        return arm==n;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/armstrong-numbers2727/1)