class Solution {
    public boolean sumOfNumberAndReverse(int num) {
        
        if(num==0)
            return true;
            
        for(int i=1; i<=num; i++){

            String sn = i+"";
            StringBuilder sb1 = new StringBuilder(sn);
            StringBuilder sb2 = sb1.reverse();
            //int num1 = Integer.parseInt(sb1.toString());
            int num2 = Integer.parseInt(sb2.toString());

            if(i+num2==num)
                return true;
        }

        return false;
    }
}