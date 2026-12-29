class Solution {
    public int[] productExceptSelf(int[] nums) {
        int prd = 1;
        for(int i=0; i<nums.length; i++){

            prd *= nums[i];
        }

        int res[] = new int[nums.length];

        for(int i=0; i<nums.length; i++){

            if(nums[i]!=0){
                res[i] = prd/nums[i];
            }

            else{
                int newprd=1;
                for(int j=0; j<nums.length; j++){
                    
                    if(i!=j){
                        newprd*=nums[j];
                    }
                }
                res[i] = newprd;
            }
        }
        
        return res;
    }
}