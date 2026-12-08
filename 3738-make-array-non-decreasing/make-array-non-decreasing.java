class Solution {
    public int maximumPossibleSize(int[] nums) {
        int n=nums.length;
        int count=0;int ref=nums[0];
        for(int num:nums){
            if(ref<=num){
                count++;
                ref=num;
            }
        }
        return count;
    }
}