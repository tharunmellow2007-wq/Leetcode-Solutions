class Solution {
    public boolean isIdealPermutation(int[] nums) {
        int n=nums.length;
        int max=nums[0];
        for(int i=0;i<n-1;i++){
            if(nums[i+1]<max && max!=nums[i]){
                return false;
            }
            if(nums[i]>max){
                max=nums[i];
            }
        }
        return true;
    }
}