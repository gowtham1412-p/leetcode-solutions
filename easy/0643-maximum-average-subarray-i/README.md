# Maximum Average Subarray I

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums` consisting of `n` elements, and an integer `k`.

Find a contiguous subarray whose **length is equal to** `k` that has the maximum average value and return *this value*. Any answer with a calculation error less than `10-5` will be accepted.

 

Original
Java
**Example 1:**

```
Input: nums = [1,12,-5,-6,50,3], k = 4
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75

```

**Example 2:**

```
Input: nums = [5], k = 1
Output: 5.00000

```

 

**Constraints:**

- n == nums.length
- 1 <= k <= n <= 105
- -104 <= nums[i] <= 104

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 45.11%)  
**Memory:** 69.2 MB (beats 45.93%)  
**Submitted:** 2026-12-02T14:17:37.153Z  

```java
class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int n=nums.length;
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int r=0;r<n;r++){
            sum+=nums[r];

            if(r>=k){
                sum-=nums[r-k];
            }
            if(r>=k-1){
                max=Math.max(max,sum);
            }
        }
         return (double)max/k;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-average-subarray-i/)