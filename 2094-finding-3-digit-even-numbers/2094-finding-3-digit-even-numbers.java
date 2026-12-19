class Solution {
    public int[] findEvenNumbers(int[] digits) {
        int collection[] = new int[10];
         
        for(int i=0; i<digits.length; i++){
            collection[digits[i]]++;
        }
        HashSet<Integer> set = new HashSet<>();

        //num-> ones: 2,4,6,8,0
        //twoes: 0-9
        //threes: 0->x   1-9

        for(int i=1; i<=9; i++){
            for(int j=0; j<=9; j++){
                for(int k=0; k<=8; k=k+2){
                    int freq_i = collection[i];
                    int freq_j = collection[j];
                    int freq_k = collection[k];

                    if(freq_i > 0){
                        freq_i--;
                        if(i==j){
                            freq_j=freq_i;
                        }
                        if(freq_j>0){
                            freq_j--;
                            if(j==k){
                                freq_k=freq_j;
                            }
                            else if(i==k){
                                freq_k = freq_i;
                            }
                            if(freq_k>0){
                                int num = i*100 + j*10 + k;
                                set.add(num);
                            }
                        }
                    }
                }
            }
        }
        int res[] = new int[set.size()];
        int i=0;
        for(int item:set){
            res[i]=item;
            i++;
        }
        Arrays.sort(res);
        return res;
    }
}
