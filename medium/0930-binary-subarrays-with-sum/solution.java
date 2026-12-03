class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        int prefix=0;
        int count=0;
        for(int num:nums){
            prefix+=num;
            count+=map.getOrDefault(prefix-goal,0);
            map.put(prefix,map.getOrDefault(prefix,0)+1);

        }
        return count;
        
        
    }
}