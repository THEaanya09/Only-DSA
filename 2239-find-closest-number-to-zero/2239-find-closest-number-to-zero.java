class Solution {
    public int findClosestNumber(int[] nums) {
        int min = Integer.MAX_VALUE;
        int ans=0;

        for(int i=0; i<nums.length; i++){
            
            if(min>Math.abs(nums[i])){
                ans=nums[i];
                min = Math.abs(nums[i]);
            }

            if(min==Math.abs(nums[i])){
                ans=Math.max(ans, nums[i]);
            }
            
        }
        return ans;
    }
}