class Solution {
    public int[] sortByReflection(int[] nums) {
        int arr[][] = new int[nums.length][2];

        for(int i=0; i<nums.length; i++){

            StringBuilder temp = new StringBuilder("" + Integer.toBinaryString(nums[i]));
            temp = temp.reverse();

            arr[i][1] = Integer.parseInt(temp.toString(), 2);
            arr[i][0] = nums[i];
        }

        Arrays.sort(arr, (a, b) -> {
            if (a[1] != b[1]) {
                return Integer.compare(a[1], b[1]);
            }
            return Integer.compare(a[0], b[0]);
        });

        for (int i = 0; i < nums.length; i++) {
            nums[i] = arr[i][0];
        }

        return nums;        
    }
}
