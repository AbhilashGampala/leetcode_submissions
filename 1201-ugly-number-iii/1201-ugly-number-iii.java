class Solution {
    public long gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    public long lcm(int a,int b){
        return (a/gcd(a,b))*b;
    }
    public long f(int k,int a,int b,int c){
        return k/a +k/b +k/c - k/(lcm(a,b)) -k/(lcm(b,c)) -k/(lcm(c,a)) +k/lcm((int)lcm(a,b),c);
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        if(n==1) return 1;
        int low=1;
        int high=(int)2e9;
        int ans=0;
        while(low<=high){
            int mid=(high-low)/2+low;
            long k=f(mid,a,b,c);
            if(k<n) low=mid+1;
            else { 
                ans=mid;
                high=mid-1;
            }
        }
        return ans;
    }
}