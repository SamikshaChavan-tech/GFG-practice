# N-th Tribonacci Number

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

The Tribonacci sequence Tn is defined as follows: 

T0 = 0, T1 = 1, T2 = 1, and Tn+3 = Tn + Tn+1 + Tn+2 for n >= 0.

Given `n`, return the value of Tn.

 

Original
Java
 **Example 1:** 

```
Input: n = 4
Output: 4
Explanation:
T_3 = 0 + 1 + 1 = 2
T_4 = 1 + 1 + 2 = 4

```

 **Example 2:** 

```
Input: n = 25
Output: 1389537

```

 

 **Constraints:** 

- `0 <= n <= 37`
- The answer is guaranteed to fit within a 32-bit integer, ie. `answer <= 2^31 - 1`.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 41.9 MB (beats 7.56%)  
**Submitted:** 2027-01-02T17:02:06.077Z  

```java
class Solution {
    public int tribonacci(int n) {
        int [] arr=new int[38];
        arr[0]=0;
        arr[1]=1;
        arr[2]=1;
        for(int i=0;i<arr.length-3;i++){
            arr[i+3]=arr[i]+arr[i+1]+arr[i+2];
        }
        return arr[n];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/n-th-tribonacci-number/)