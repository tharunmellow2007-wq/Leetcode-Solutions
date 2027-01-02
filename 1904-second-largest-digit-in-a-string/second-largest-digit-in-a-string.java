class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        int fir=-1,sec=-1;
        for(int i=0;i<n;i++){
            if(s.charAt(i)-'0'<10){
                int a=s.charAt(i)-'0';
                if(a>fir){
                    sec=fir;
                    fir=a;
                    System.out.println(fir);
                }
                else if(a>sec && a!=fir){
                    sec=a;
                }
            }
        }
        return sec;
    }
}