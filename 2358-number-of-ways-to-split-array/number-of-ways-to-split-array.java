class Solution {
    public int waysToSplitArray(int[] nums) {
        int n=nums.length;
        long presum=0;
        long cursum=0;
        int count=0;
        for(int i=0;i<n;i++){
            presum+=nums[i];
        }
        for(int i=0;i<n-1;i++){
            cursum+=nums[i];
            presum-=nums[i];
            if(cursum>=presum){
                count++;
            }
        }
        return count;
    }
}