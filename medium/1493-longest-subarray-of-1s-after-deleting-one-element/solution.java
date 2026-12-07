class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int ans=0;
        int zero=0;
        int l=0;
        for(int r=0;r<n;r++){
            if(nums[r]==0){
                zero++;
            }
            while(zero>1){
                if(nums[l]==0){
                    zero--;
                }
                    l++;
            }
            ans=Math.max(ans,r-l);

        }
        return ans;

    }
}