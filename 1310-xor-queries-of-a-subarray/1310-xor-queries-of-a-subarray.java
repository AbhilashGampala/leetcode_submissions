class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) {
        int n=arr.length;
        int m=queries.length;
        int[] dp=new int[n];
        for(int i=0;i<n;i++){
            if(i==0) dp[i]=arr[i];
            else{
                dp[i]=dp[i-1]^arr[i];
            }
        }
        int[] ans=new int[m];
        for(int i=0;i<m;i++){
            int l=queries[i][0];
            int r=queries[i][1];
            if(l==0){
                ans[i]=dp[r];
            }
            else{
                ans[i]=dp[r]^dp[l-1];
            } 
        }
        return ans;
    }
}