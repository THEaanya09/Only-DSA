class Solution {
    public int minMaxDifference(int num) {
        String temp = String.valueOf(num);
        
        char tochange = '9';
        for (int i = 0; i < temp.length(); i++) {
            if (temp.charAt(i) != '9') {
                tochange = temp.charAt(i);
                break;
            }
        }
        

        char mintochange = temp.charAt(0);
        
        String max = temp.replace(tochange, '9');
        String min = temp.replace(mintochange, '0');
        
        return Integer.parseInt(max) - Integer.parseInt(min);
    }
}
