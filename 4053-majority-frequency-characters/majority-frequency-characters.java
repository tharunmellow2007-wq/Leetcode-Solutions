class Solution {
    public String majorityFrequencyGroup(String s) {
        int n=s.length();
        int[] arr=new int[26];
        for(int i=0;i<n;i++){
            arr[s.charAt(i)-'a']++;
        }
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<26;i++){
            if(arr[i]!=0){
                hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
            }
            
        }int max=0;int comp=0;
        for(int num:hm.keySet()){
            if(hm.get(num)>max){
                max=hm.get(num);
                comp=num;
            }
            else if(hm.get(num)==max && num>comp){
                comp=num;
            }
        }String res="";
        for(int i=0;i<26;i++){
            if(comp==arr[i]){
                res+=(char)(i+97);
            }
        }
        return res;
    }
}