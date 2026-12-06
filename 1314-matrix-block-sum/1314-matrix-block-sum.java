class Solution {
    int[][] pre;
    public void help(int[][] mat){
        int n=mat.length;
        int m=mat[0].length;
        pre=new int[n][m];
        pre[0][0]=mat[0][0];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0&&j==0) continue;
                else if(i==0){
                    pre[i][j]=mat[i][j]+pre[i][j-1];
                }
                else if(j==0){
                    pre[i][j]=pre[i-1][j]+mat[i][j];
                }
                else{
                    pre[i][j]=mat[i][j]+pre[i-1][j]+pre[i][j-1]-pre[i-1][j-1];
                }
            }

        }
    }
    public int[][] matrixBlockSum(int[][] mat, int k) {
        help(mat);
        int n=mat.length;
        int m=mat[0].length;
        int[][] ans=new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                int row1=Math.max(i-k,0);
                int row2=Math.min(i+k,n-1);
                int col1=Math.max(j-k,0);
                int col2=Math.min(j+k,m-1);
                ans[i][j]=sumRegion(row1,col1,row2,col2);
            }
        }
        return ans;
    }
    public int sumRegion(int row1, int col1, int row2, int col2) {

        if(col1-1<0&&row1-1>=0)  return pre[row2][col2]-pre[row1-1][col2];
        if(col1-1>=0&&row1-1<0)  return pre[row2][col2]-pre[row2][col1-1];
        if(col1-1<0&&row1-1<0) return pre[row2][col2];

       return pre[row2][col2]-pre[row2][col1-1]-pre[row1-1][col2]+pre[row1-1][col1-1];
    }
}