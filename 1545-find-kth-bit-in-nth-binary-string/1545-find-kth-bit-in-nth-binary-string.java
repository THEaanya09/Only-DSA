class Solution {
    public char findKthBit(int n, int k) {
        StringBuilder sb = new StringBuilder("0");

        if(k==1)
            return '0';

        for(int i=2; i<=n; i++){
            StringBuilder temp1 = invert(sb);
            String temp = sb + "1" + temp1.reverse();
            sb = new StringBuilder(temp);
        }

        return sb.charAt(k-1);
        
    }

    StringBuilder invert(StringBuilder s) {
    StringBuilder result = new StringBuilder();

    for(int i = 0; i < s.length(); i++) {
        result.append(s.charAt(i) == '0' ? '1' : '0');
    }

    return result;
}
}