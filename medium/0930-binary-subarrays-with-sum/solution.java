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