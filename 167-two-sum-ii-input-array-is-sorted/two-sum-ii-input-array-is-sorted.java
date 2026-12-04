class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
       int start=0,end=nums.length-1;
        while(start<end){
            if(nums[start]+nums[end]==target){
                int newarr[]={start+1,end+1};//return new int[]{start+1,end+1}
                return newarr;
            }else if(nums[start]+nums[end]<target){
                start++;
            }else{
                end--;
            }
        }
        return null;//return new int[]{-1,-1}
    }
}