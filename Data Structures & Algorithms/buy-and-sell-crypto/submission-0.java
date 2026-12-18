class Solution {
    // [10,1,5,6,7,1]
    public int maxProfit(int[] prices) {
        int max = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < min) {
                min = prices[i]; // update the min with number already we're iterated (1)
            } else {
                max = Math.max(max, prices[i] - min);
            }
        }


        return max;
    }
}
