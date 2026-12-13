package com.heima.ocmcatmanagement;

public class leetcode122 {
        public static int maxProfit(int[] prices) {
            //找最低点和最高点。
            int low=0;
            int high=0;
            int before=0;
            int after=0;
            int profit=0;

            for(int i=0;i<prices.length;i++){
                if(i==prices.length-1){
                    if(before>=0){
                        high=prices[i];
                        profit+=(high-low);
                    }
                    continue;
                }
                after=prices[i+1]-prices[i];

                if(after>=0&&before<=0){
                    low=prices[i];
                }
                if(before>=0&&after<0&&before!=0){
                    //找到最高点就卖出？
                    high=prices[i];
                    profit+=(high-low);
                }
                before=after;
            }
            return profit;
        }

    public static void main(String[] args) {
        int[] ints = new int[]{3,3};
        int i = maxProfit(ints);
        System.out.println(i);
    }
}
