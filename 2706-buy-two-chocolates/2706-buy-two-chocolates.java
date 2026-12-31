class Solution {
    public int buyChoco(int[] prices, int money) {
        
        Arrays.sort(prices);
        int mon = money;

        for(int i=0; i<2; i++){

            mon -= prices[i];
        }

        if(mon<0)
            return money;

        else 
            return mon;
    }
}