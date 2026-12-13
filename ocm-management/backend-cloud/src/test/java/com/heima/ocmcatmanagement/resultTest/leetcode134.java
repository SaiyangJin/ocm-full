package com.heima.ocmcatmanagement.resultTest;

public class leetcode134 {
        public static int canCompleteCircuit(int[] gas, int[] cost) {
            //有了思路，如何实现(java)
            for(int j=0;j<gas.length;j++){
                int rest=0;
                //取余实现循环效果，取余发现和起点一样说明过了。
                int startIndex=j;
                int i=startIndex;
                do{
                    int newInt=i%gas.length;
                    rest+=gas[newInt]-cost[newInt];
                    i++;
                }while((i%gas.length)!=startIndex&&rest>=0);
                if(rest>=0){
                    return startIndex;
                }
            }
            return -1;
        }

    public static void main(String[] args) {
        int[] gas={2,3,4};
        int[] cost={3,4,3};
        canCompleteCircuit(gas,cost);
    }
}
