class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n=arr.length;
        HashMap<String,Integer> hm=new HashMap<>();
        for(int i=0;i<n;i++){
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        for(String a:arr){
            if(hm.get(a)==1){
                if(k>1){
                    k--;
                }else{
                    return a;
                }
            }
        }
        return "";
    }
}