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