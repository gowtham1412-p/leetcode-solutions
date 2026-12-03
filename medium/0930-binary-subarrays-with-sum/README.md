# Binary Subarrays With Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a binary array `nums` and an integer `goal`, return *the number of non-empty **subarrays** with a sum* `goal`.

A **subarray** is a contiguous part of the array.

 

Original
Java
**Example 1:**

```
Input: nums = [1,0,1,0,1], goal = 2
Output: 4
Explanation: The 4 subarrays are bolded and underlined below:
[1,0,1,0,1]
[1,0,1,0,1]
[1,0,1,0,1]
[1,0,1,0,1]

```

**Example 2:**

```
Input: nums = [0,0,0,0,0], goal = 0
Output: 15

```

 

**Constraints:**

- 1 <= nums.length <= 3 * 104
- nums[i] is either 0 or 1.
- 0 <= goal <= nums.length

## Solution

**Language:** Java  
**Runtime:** 23 ms (beats 32.43%)  
**Memory:** 50 MB (beats 87.06%)  
**Submitted:** 2026-12-03T05:49:43.297Z  

```java
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int prefix=0;
        int count=0;
        for(int num:nums){
            prefix+=num;
            count+=map.getOrDefault(prefix-goal,0);
            map.put(prefix,map.getOrDefault(prefix,0)+1);

        }
        return count;
        
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/binary-subarrays-with-sum/)