class Solution {
    public int countTriplets(int[] arr) {
        int n=arr.length;
        int[] dp=new int[n+1];
        for(int i=0;i<n;i++){
            dp[i+1]=arr[i]^dp[i];
        }
        int count=0;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if((dp[j+1]^dp[i])==0) count+=(j-i);
            }
        }
        return count;
    }
}