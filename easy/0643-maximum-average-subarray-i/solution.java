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