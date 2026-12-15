class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        int topi=-1,topj=-1;
        ArrayList<int []> arr1=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(land[i][j]==1 && (i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)){
                    topi=i;topj=j;
                    while(topi+1<n && land[topi+1][topj]==1)topi++;
                    while(topj+1<m && land[topi][topj+1]==1)topj++;
                    arr1.add(new int[]{i,j,topi,topj});
                }
            }
        }

        return arr1.toArray(new int[arr1.size()][]);
    }
}
