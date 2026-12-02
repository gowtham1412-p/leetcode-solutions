class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int n=nums.length;
        int minlen=Integer.MAX_VALUE,sum=0;
        for(int r=0;r<n;r++){
            sum+=nums[r];
            while(sum>=target){
                minlen=Math.min(minlen,r-l+1);
                sum-=nums[l];
                l++;
            }
        }
        return minlen==Integer.MAX_VALUE ? 0 : minlen;
    }
}