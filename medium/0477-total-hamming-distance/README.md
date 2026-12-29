# Total Hamming Distance

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

The Hamming distance between two integers is the number of positions at which the corresponding bits are different.

Given an integer array `nums`, return *the sum of **Hamming distances** between all the pairs of the integers in* `nums`.

 

**Example 1:**

```
Input: nums = [4,14,2]
Output: 6
Explanation: In binary representation, the 4 is 0100, 14 is 1110, and 2 is 0010 (just
showing the four bits relevant in this case).
The answer will be:
HammingDistance(4, 14) + HammingDistance(4, 2) + HammingDistance(14, 2) = 2 + 2 + 2 = 6.

```

**Example 2:**

```
Input: nums = [4,14,4]
Output: 4

```

 

**Constraints:**

- 1 <= nums.length <= 104
- 0 <= nums[i] <= 109
- The answer for the given input will fit in a 32-bit integer.

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 51.48%)  
**Memory:** 47.9 MB (beats 7.80%)  
**Submitted:** 2026-12-29T05:26:25.282Z  

```java
class Solution {
    public int totalHammingDistance(int[] nums) {
        int n=nums.length;
        long ans=0;
        for(int b=0;b<31;b++){
            long count=0,ucount=0;
            for(int i=0;i<n;i++){
                if(((nums[i]>>b)&1)==1){
                    count++;
                }
            }
            ans+=count*(n-count);
        }
        return (int)ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/total-hamming-distance/)