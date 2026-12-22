class Solution {
    public int minDeletion(String s, int k) {
        int n=s.length();
        int[] arr=new int[26];
        int count=0;int res=0;
        for(int i=0;i<n;i++){
            int t=s.charAt(i)-'a';
            if(arr[t]==0){count++;}
            arr[t]++;
        }if(count<=k){return 0;}
        count=count-k;
        Arrays.sort(arr);
        for(int i=0;i<26;i++){
            if(arr[i]!=0 && count>0){
                res+=arr[i];
                count--;
            }
        }
        return res;
    }
}