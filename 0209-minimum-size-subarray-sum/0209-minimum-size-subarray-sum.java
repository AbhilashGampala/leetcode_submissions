class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int tot=0;
        for(int i:nums){
            tot+=i;
        }
        if(tot<target) return 0;
        int l=0;
        int sum=0;
        int ans=Integer.MAX_VALUE;
        for(int r=0;r<n;r++){
            sum+=nums[r];
            while(target<=sum){
                ans=Math.min(ans,r-l+1);
                sum-=nums[l];
                l=l+1;
            }
        }
        return ans;
    }
}