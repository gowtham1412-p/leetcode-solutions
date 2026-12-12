# Maximum Product of Three Elements After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

You **must** replace **exactly one** element in the array with **any** integer value in the range `[-105, 105]` (inclusive).

After performing this single replacement, determine the **maximum possible product** of **any three** elements at **distinct indices** from the modified array.

Return an integer denoting the **maximum product** achievable.

 

Original
Java
**Example 1:**

**Input:** nums = [-5,7,0]

**Output:** 3500000

**Explanation:**

Replacing 0 with -105 gives the array `[-5, 7, -105]`, which has a product `(-5) * 7 * (-105) = 3500000`. The maximum product is 3500000.

**Example 2:**

**Input:** nums = [-4,-2,-1,-3]

**Output:** 1200000

**Explanation:**

Two ways to achieve the maximum product include:

- [-4, -2, -3] → replace -2 with 105 → product = (-4) * 105 * (-3) = 1200000.
- [-4, -1, -3] → replace -1 with 105 → product = (-4) * 105 * (-3) = 1200000.
The maximum product is 1200000.

**Example 3:**

**Input:** nums = [0,10,0]

**Output:** 0

**Explanation:**

There is no way to replace an element with another integer and not have a 0 in the array. Hence, the product of all three elements will always be 0, and the maximum product is 0.

 

**Constraints:**

- 3 <= nums.length <= 105
- -105 <= nums[i] <= 105

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 94.55%)  
**Memory:** 96.9 MB (beats 23.64%)  
**Submitted:** 2026-12-12T12:32:26.398Z  

```java
class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        long max1=0;
        long max2=0;
        for(int num:nums){
            long nmm=Math.abs((long)num);
            if(nmm>max1){
                max2=max1;
                max1=nmm;
            }else if(nmm>max2){
                max2=nmm;
            }
        }
        long ans=max1*max2*100000L;
        return ans;        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)