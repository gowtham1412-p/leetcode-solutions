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
**Runtime:** 2679 ms (beats 5.04%)  
**Memory:** 49.8 MB (beats 94.57%)  
**Submitted:** 2026-12-03T05:35:25.785Z  

```java
class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n=nums.length;
        int pre[]=new int[n+1];
        int right=0,left=n-1;
        for(int i=0;i<n;i++){
            pre[i+1]=pre[i]+nums[i];
        }
        int count=0;
        for(int l=0;l<n;l++){
            for(int r=l;r<n;r++){
                if(pre[r+1]-pre[l]==goal){
                    count++;
                }
            }
        }
        return count;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/binary-subarrays-with-sum/)