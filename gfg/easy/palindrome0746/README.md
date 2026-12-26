# Palindrome Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer `n`. Your task is to find if it is a palindrome.

 **Examples:** 

```
Input: n = 555
Output: true
Explanation: The number 555 reads the same backward as forward, so it is a palindrome.
``` ```
Input: n = 123
Output: false
Explanation: The number 123 reads differently backward (321), so it is not a palindrome.
``` ```
Input: n = -121
Output: true
Explanation: if number is palindrome, mainly ignore sign.
```

## Solution

**Language:** Java  
**Runtime:** 0.12 s  
**Memory:** N/A  
**Submitted:** 2026-12-26T19:59:57.897Z  

```java
class Solution {
    public boolean isPalindrome(int n) {
            int num=n;
            int rev=0;
            while(num!=0){
                int rem=num%10;
                rev=rev*10+rem;
                num/=10;
            }
            return n==rev;
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/palindrome0746/1)