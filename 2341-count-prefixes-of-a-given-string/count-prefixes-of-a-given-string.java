class Solution {
    public int countPrefixes(String[] words, String s) {
        int n=words.length;
        int n1=s.length();
        int count=0;
        for(int i=0;i<n;i++){
            int n2=words[i].length();
            boolean flag=true;
            if(n2>n1)continue;
            for(int j=0;j<n2;j++){
                if(words[i].charAt(j)!=s.charAt(j)){
                    flag=false;break;
                }
            }
            if(flag)count++;
        }
        return count;
    }
}