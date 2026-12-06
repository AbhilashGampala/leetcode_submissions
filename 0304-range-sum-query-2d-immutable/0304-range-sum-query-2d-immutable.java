class NumMatrix {
    int[][] pre;

    public NumMatrix(int[][] mat) {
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
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(pre[i][j]+" ");
            }
            System.out.println();
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {

        if(col1-1<0&&row1-1>=0)  return pre[row2][col2]-pre[row1-1][col2];
        if(col1-1>=0&&row1-1<0)  return pre[row2][col2]-pre[row2][col1-1];
        if(col1-1<0&&row1-1<0) return pre[row2][col2];

       return pre[row2][col2]-pre[row2][col1-1]-pre[row1-1][col2]+pre[row1-1][col1-1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */