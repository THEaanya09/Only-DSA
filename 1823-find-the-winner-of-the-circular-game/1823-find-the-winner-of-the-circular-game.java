class Solution {
    public int findTheWinner(int n, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=1; i<=n; i++){
            list.add(i);
        }
        int res = solve(list, k, 0);
        return res;
    }

    int solve(ArrayList<Integer> list, int k, int curr){

        if(list.size()==1)
            return list.get(0);

        int index = (curr+k-1)%list.size();
        list.remove(index);

        return solve(list, k, (index)%list.size()); 
    }
}