class Solution {
    public int[] getStrongest(int[] arr, int k) {
        Arrays.sort(arr);

        int m = arr[(arr.length-1)/2];

Integer[] boxed = Arrays.stream(arr).boxed().toArray(Integer[]::new);

Arrays.sort(boxed, (a, b) -> {
    int diff = Math.abs(b - m) - Math.abs(a - m);
    if (diff != 0) return diff;
    return b - a;
});

        int res[] = new int[k];

        for(int i=0; i<k; i++){
            res[i] = boxed[i];
        }
        
        return res;
    }
}