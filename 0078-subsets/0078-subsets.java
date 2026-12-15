class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        ArrayList<List<Integer>> res = new ArrayList<>();

        solve(res, 0, nums, new ArrayList<Integer>());

        return res;
    }

    void solve(ArrayList<List<Integer>> res, int index,
               int[] nums, ArrayList<Integer> list) {

        if(index == nums.length) {
            res.add(new ArrayList<>(list));
            return;
        }

        // Include
        list.add(nums[index]);
        solve(res, index + 1, nums, list);

        // Backtrack
        list.remove(list.size() - 1);

        // Exclude
        solve(res, index + 1, nums, list);
    }
}