class Solution {
    public int findFinalValue(int[] nums, int og) {

        while(search(nums, og)!=-1){
            og = og*2;
        }

        return og;
    }

    int search(int arr[], int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target)
                return i;
        }
        return -1;
    }
}