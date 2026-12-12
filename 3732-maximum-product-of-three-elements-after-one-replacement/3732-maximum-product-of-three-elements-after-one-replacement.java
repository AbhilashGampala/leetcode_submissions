class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(Math.abs(nums[i])>Math.abs(max1)){
                max2=max1;
                max1=nums[i];
            }
            else if(Math.abs(nums[i])>Math.abs(max2)){
                max2=nums[i];
            }
        }
        System.out.println(max1+" "+max2);
        return Math.abs((long)max1*max2*100000);



















        // int n=nums.length;
        // int zeroCount=0;
        // int min=0;
        // for(int i=0;i<n;i++){
        //     if(nums[i]==0) zeroCount++;
        //     else if(Math.abs(nums[min])>Math.abs(nums[i]))
        //         min=i;
        // }
        // System.out.println(min+" "+zeroCount);
        // long ans=1;
        // if(zeroCount>1) return 0;
        // else if(zeroCount==1) {
        //     for(int i:nums){
        //         if(i!=0) ans*=i;
        //     }
        //     ans*=100000;  
        // }
        // else{
        //     for(int i=0;i<n;i++){
        //         if(min!=i) ans*=nums[i];
        //     }
        //     ans*=100000;
        // }


        // return Math.abs(ans);
    }
}
