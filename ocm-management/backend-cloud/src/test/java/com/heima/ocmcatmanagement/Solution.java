package com.heima.ocmcatmanagement;

import java.util.ArrayList;
import java.util.List;

class Solution {
    private static List<List<Integer>> res=new ArrayList<>();
    private static List<Integer> path=new ArrayList<>();
    public static List<List<Integer>> subsets(int[] nums) {
        traversal(nums,0);
        return res;
    }
    public static void traversal(int[] nums,int startIndex){
        if(startIndex>=nums.length){
            return;
        }
        for(int i=startIndex;i<nums.length;i++){
            path.add(nums[i]);
            res.add(new ArrayList<>(path));
            traversal(nums,i+1);
            path.remove(path.size()-1);
        }
    }

    public static void main(String[] args) {
        subsets(new int[]{1,2,3});
    }
}
