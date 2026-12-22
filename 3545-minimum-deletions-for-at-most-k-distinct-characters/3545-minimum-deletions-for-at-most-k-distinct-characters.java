class Solution {
    public int minDeletion(String s, int k) {
        
        int freq[] = new int[26];

        for(int i=0; i<s.length(); i++){

            char ch = s.charAt(i);
            freq[ch-'a']++;
        }

        int size=0;
        for(int i=0; i<26; i++){

            if(freq[i]!=0)
                size++;
        }
        int count=0;

        if(size<=k)
            return 0;
            

        else{
            int index=0;
            Arrays.sort(freq);
            while(size>k){

                if(freq[index]!=0){
                    size -= 1;
                    count += freq[index];
                }

                index++;
            }
        }

        return count;
    }
}