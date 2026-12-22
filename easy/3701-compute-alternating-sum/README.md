# Compute Alternating Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

The **alternating sum** of `nums` is the value obtained by **adding** elements at even indices and **subtracting** elements at odd indices. That is, `nums[0] - nums[1] + nums[2] - nums[3]...`

Return an integer denoting the alternating sum of `nums`.

 

Original
Java
**Example 1:**

**Input:** nums = [1,3,5,7]

**Output:** -4

**Explanation:**

- Elements at even indices are nums[0] = 1 and nums[2] = 5 because 0 and 2 are even numbers.
- Elements at odd indices are nums[1] = 3 and nums[3] = 7 because 1 and 3 are odd numbers.
- The alternating sum is nums[0] - nums[1] + nums[2] - nums[3] = 1 - 3 + 5 - 7 = -4.

**Example 2:**

**Input:** nums = [100]

**Output:** 100

**Explanation:**

- The only element at even indices is nums[0] = 100 because 0 is an even number.
- There are no elements on odd indices.
- The alternating sum is nums[0] = 100.

 

**Constraints:**

- 1 <= nums.length <= 100
- 1 <= nums[i] <= 100

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 46.2 MB (beats 12.47%)  
**Submitted:** 2026-12-22T18:09:18.371Z  

```java
class Solution {
    public int alternatingSum(int[] nums) {
        int n=nums.length;
        int odd=0;
        int even=0;
        for(int i=0;i<n;i+=2){
            even+=nums[i];
        }
        for(int i=1;i<n;i+=2){
            odd+=nums[i];
        }
        return even-odd;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/compute-alternating-sum/)