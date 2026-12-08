class Solution {
    public int[][] modifiedMatrix(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
       
        for(int i=0;i<m;i++){ 
            int min=Integer.MIN_VALUE;
            ArrayList<Integer> al=new ArrayList<>();
            for(int j=0;j<n;j++){
                int a=matrix[j][i];
                if(a==-1)al.add(j);
                if(a>min)min=a;
            }if(!al.isEmpty()){
                for(int k=0;k<al.size();k++){
                    matrix[al.get(k)][i]=min;
                }
            }
        }
        return matrix;
    }
}