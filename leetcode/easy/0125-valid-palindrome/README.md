# Valid Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` *if it is a **palindrome**, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.

```

 **Example 2:** 

```
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.

```

 **Example 3:** 

```
Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.

```

 

 **Constraints:** 

- `1 <= s.length <= 2 * 105`
- `s` consists only of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 99.71%)  
**Memory:** 43.7 MB (beats 71.33%)  
**Submitted:** 2026-12-29T19:49:29.215Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
        int i=0,j=s.length()-1;
        while(i<=j){
            int ch1=Character.toLowerCase(s.charAt(i));
            int ch2=Character.toLowerCase(s.charAt(j));
            if(((ch1>=97 && ch1<=122) || (ch1>=48 && ch1<=57)) && ((ch2>=97 && ch2<=122) || (ch2>=48 && ch2<=57))){
                if(ch1!=ch2){
                    return false;
                }
                i++;
                j--;
            }
            else if(((ch1>=97 && ch1<=122) || (ch1>=48 && ch1<=57)) ){
                j--;
            }
            else {
                i++;
            }
    
        }
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome/)