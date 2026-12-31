class Solution {
    public String[] sortPeople(String[] n, int[] h) {
        HashMap<Integer, String> map = new HashMap<>();

        for(int i=0; i<h.length; i++){

            map.put(h[i], n[i]);
        }

        Arrays.sort(h);
        int count=0;

        for(int i=n.length-1; i>=0; i--){

            n[i] = map.get(h[count]);
            count++;
        }

        return n;
    }
}