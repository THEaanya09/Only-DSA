class Solution {
    public List<Integer> luckyNumbers(int[][] m) {
        
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i<m.length; i++){
            for(int j=0; j<m[i].length; j++){

                min = Math.min(m[i][j], min);
            }
            map.put(min, map.getOrDefault(min,0)+1);
            min = Integer.MAX_VALUE;
        }

        for(int j=0; j<m[0].length; j++){
            for(int i=0; i<m.length; i++){

                max = Math.max(m[i][j], max);
            }
            map.put(max, map.getOrDefault(max,0)+1);
            max = Integer.MIN_VALUE;
        }

        List<Integer> res = new ArrayList<>();
        for (int key : map.keySet()) {
            if (map.get(key) == 2) {
                res.add(key);
            }
        }

        return res;
    }
}