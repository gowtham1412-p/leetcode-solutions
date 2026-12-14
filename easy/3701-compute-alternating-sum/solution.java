class Solution {
    public int alternatingSum(int[] nums) {
        int n=nums.length;
        int odd=0;
        int even=0;
        for(int i=0;i<n;i+=2){
            even+=nums[i];
        }
        for(int i=1;i<n;i+=2){
            odd+=nums[i];
        }
        return even-odd;
    }
}