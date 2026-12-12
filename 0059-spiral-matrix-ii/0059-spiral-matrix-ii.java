class Solution {
    public int[][] generateMatrix(int n) {
        int[][] ans=new int[n][n];
        int c=1;
        int top=0;
        int bottom=n-1;
        int right=n-1;
        int left=0;
        while(left<=right&&top<=bottom){
            for(int i=left;i<=right;i++){
                ans[top][i]=(c++);
            }
            top=top+1;
            for(int i=top;i<=bottom;i++){
                ans[i][right]=(c++);
            }
            right=right-1;
            if(left<=right&&top<=bottom){
                for(int i=right;i>=left;i--){
                    ans[bottom][i]=(c++);
                }
                bottom--;
                for(int i=bottom;i>=top;i--){
                    ans[i][left]=(c++);
                }
                left++;
            }
        }
        return ans;
    }
}