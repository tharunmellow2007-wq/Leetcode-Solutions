class Solution {
    public int maximumPossibleSize(int[] nums) {
        int n=nums.length;
        int count=1;int ref=nums[0];
        for(int i=1;i<n;i++){
            if(ref<=nums[i]){
                count++;
                ref=nums[i];
            }
        }
        return count;
    }
}