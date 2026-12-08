class Solution {
    public int minimumAverageDifference(int[] arr) {
        int n=arr.length;
        if(n==1)return 0;
        long presum=0;
        long cursum=0;
        int result=0;
        long min=Integer.MAX_VALUE;
        long diff=0;
        for(int i=0;i<n;i++){
            presum+=arr[i];
        }
        for(int i=0;i<n;i++){
            cursum+=arr[i];
            presum-=arr[i];
            if(i==n-1){
                diff=(cursum/(i+1));
            }else{
                diff=Math.abs((cursum/(i+1))-(presum/(n-i-1)));
            }
            if(min>diff){
                min=diff;
                result=i;
            }
        }
        return result;
    }
}