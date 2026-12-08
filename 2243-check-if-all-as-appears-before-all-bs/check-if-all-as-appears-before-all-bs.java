class Solution {
    public boolean checkString(String s) {
        int n=s.length();int count=0;
        for(int i=0;i<n-1;i++){
            int diff=(s.charAt(i)-'a')-(s.charAt(i+1)-'a');
            if(diff==1)return false;
            if(diff==-1)count++;
        }
        return count<=1;
    }
}