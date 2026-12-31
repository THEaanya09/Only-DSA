class Solution {
    public int[] mostCompetitive(int[] nums, int k) {

        int canrem=nums.length-k;
        Stack<Integer> st = new Stack<>();

        for(int i=0; i<nums.length; i++){

            if(st.isEmpty())
                st.push(nums[i]);

            else{

                if(st.peek()>nums[i] && canrem!=0){

                    while(!st.isEmpty() && st.peek() > nums[i] && canrem!=0){
                        canrem--;
                        st.pop();
                    }

                    st.push(nums[i]);
                }

                else{

                    st.push(nums[i]);
                }
            }
        }
        int res[] = new int[k];
        while(st.size() != k){
            st.pop();
        }
        
        for(int i=k-1; i>=0; i--){

            res[i] = st.pop();
        }

        return res;
    }
}