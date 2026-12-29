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