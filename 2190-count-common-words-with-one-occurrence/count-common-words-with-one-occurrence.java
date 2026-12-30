class Solution {
    public int countWords(String[] words1, String[] words2) {
        int n=words1.length;
        int m=words2.length;
        HashMap<String,Integer> hm1=new HashMap<>();
        HashMap<String,Integer> hm2=new HashMap<>();
        for(int i=0;i<n;i++){
            hm1.put(words1[i],hm1.getOrDefault(words1[i],0)+1);
        }
        for(int i=0;i<m;i++){
            hm2.put(words2[i],hm2.getOrDefault(words2[i],0)+1);
        }
        int count=0;
        for(String s:hm1.keySet()){
            if(hm2.containsKey(s) && hm1.get(s)==1 && hm2.get(s)==1){
                count++;
            }
        }
        return count;
    }
}